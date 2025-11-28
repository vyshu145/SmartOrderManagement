package com.smartordermanagement.orderservice.service;

import com.smartordermanagement.orderservice.Client.paymentClient;
import com.smartordermanagement.orderservice.Client.productClient;
import com.smartordermanagement.orderservice.entity.Order;
import com.smartordermanagement.orderservice.model.*;
import com.smartordermanagement.orderservice.repository.orderrepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@EnableEurekaServer
@Service
public class orderService {
     @Autowired
    private final productClient productClient;
    @Autowired
    private final paymentClient paymentClient;
    @Autowired
    private final orderrepository orderrepository;

    public orderService(productClient productClient, paymentClient paymentClient, orderrepository orderrepository) {
        this.productClient = productClient;
        this.paymentClient = paymentClient;
        this.orderrepository = orderrepository;
    }

    public Order placeOrder(OrderRequest request) {
        String mode = request.getPaymentMode() != null
                ? request.getPaymentMode().trim().toUpperCase()
                : "UNKNOWN";

        List<OrderItem> items = request.getItems();

        if (items == null || items.isEmpty()) {
            throw new RuntimeException("Order must contain at least one product item.");
        }

        List<Long> productIds = items.stream()
                .map(OrderItem::getProductId)
                .collect(Collectors.toList());

        List<Integer> quantities = items.stream()
                .map(OrderItem::getQuantity)
                .collect(Collectors.toList());

        double total = 0.0;


        for (OrderItem item : items) {
            productResponse productData = productClient.getProductById(item.getProductId());

            if (productData == null) {
                throw new RuntimeException("Product not found for ID: " + item.getProductId());
            }

            if (productData.getQuantity() < item.getQuantity()) {
                throw new RuntimeException("Out of stock for product: " + productData.getName() +
                        " (Available: " + productData.getQuantity() +
                        ", Requested: " + item.getQuantity() + ")");
            }

            total += productData.getPrice() * item.getQuantity();
        }


        Order newOrder = Order.builder()
                .productIds(productIds.stream().map(String::valueOf).collect(Collectors.joining(",")))
                .quantities(quantities.stream().map(String::valueOf).collect(Collectors.joining(",")))
                .totalAmount(total)
                .paymentMode(mode)
                .status("PENDING")
                .build();

        newOrder = orderrepository.save(newOrder);

        PaymentRequest paymentRequest = new PaymentRequest(newOrder.getId(), total, mode);
        Paymentresponse payment = paymentClient.processPayment(paymentRequest);

        if (payment == null) {
            newOrder.setStatus("FAILED");
            throw new RuntimeException("Payment Service unavailable. Please try again later.");
        }

        if ("SUCCESS".equalsIgnoreCase(payment.getStatus())) {
            newOrder.setStatus("SUCCESS");

            // Reduce stock only when payment succeeds
            for (OrderItem item : items) {
                productClient.reduceStock(item.getProductId(), item.getQuantity());
            }
        } else if ("PENDING".equalsIgnoreCase(payment.getStatus())) {
            newOrder.setStatus("PENDING");
        } else {
            newOrder.setStatus("FAILED");
        }

        return orderrepository.save(newOrder);
    }

    @CircuitBreaker(name = "productService", fallbackMethod = "productFallback")
    public productResponse getProductDetails(Long productId) {
        return productClient.getProductById(productId);
    }

    public productResponse productFallback(Long productId, Throwable throwable) {
        productResponse response = new productResponse();
        response.setName("Unknown Product");
        response.setQuantity(0);
        response.setMessage("Product Service unavailable. Please try again later.");
        return response;
    }

    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    public Paymentresponse processPayment(PaymentRequest request) {
        return paymentClient.processPayment(request);
    }

    public Paymentresponse paymentFallback(PaymentRequest request, Throwable throwable) {
        Paymentresponse response = new Paymentresponse();
        response.setStatus("FAILED");
        response.setMessage(" Payment Service temporarily unavailable. Circuit breaker triggered!");
        return response;
    }

    public Order getOrder(Long id) {
        return orderrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + id));
    }
    public List<Order> getAllOrders() {
        return orderrepository.findAll();
    }


}