package com.smartordermanagement.paymentservice.Service;


import com.smartordermanagement.paymentservice.Client.OrderClient;
import com.smartordermanagement.paymentservice.Model.OrderResponse;
import com.smartordermanagement.paymentservice.Entity.Payment;
import com.smartordermanagement.paymentservice.Model.PaymentRequest;
import com.smartordermanagement.paymentservice.Repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private  OrderClient orderClient;


    public Payment processPayment(PaymentRequest request) {


        OrderResponse orderResponse = null;
        try {
            orderResponse = orderClient.getOrderById(request.getOrderId());
        } catch (Exception e) {
            System.out.println(" Failed to contact Order Service for Order ID: " + request.getOrderId());
        }

        if (orderResponse == null || orderResponse.getTotalAmount() == null) {
            System.out.println(" Invalid order or missing total amount for Order ID: " + request.getOrderId());
            Payment failedPayment = Payment.builder()
                    .orderId(request.getOrderId())
                    .paymentMode(request.getPaymentMode())
                    .amount(0.0)
                    .status("FAILED")
                    .build();

            failedPayment.setAmount(0.0);
            return paymentRepository.save(failedPayment);
        }

        Double amount = orderResponse.getTotalAmount();
        String mode = (request.getPaymentMode() == null)
                ? ""
                : request.getPaymentMode().trim().toUpperCase();

        String status;
        switch (mode) {
            case "UPI", "CARD", "NETBANKING", "CASH" -> status = "SUCCESS";

            default -> status = "FAILED";
        }

        Payment payment = Payment.builder()
                .orderId(request.getOrderId())
                .amount(amount)
                .paymentMode(mode)
                .status(status)
                .build();
        Payment savedPayment = paymentRepository.save(payment);



        return savedPayment;
    }




    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id).orElse(null);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

}