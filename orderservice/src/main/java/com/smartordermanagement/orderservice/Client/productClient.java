package com.smartordermanagement.orderservice.Client;


import com.smartordermanagement.orderservice.model.productResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(name = "productservice")
public interface productClient {

    @GetMapping("/products/{id}")
    @CircuitBreaker(name = "productService", fallbackMethod = "getDefaultProduct")
    productResponse getProductById(@PathVariable Long id);


    @PutMapping("/products/{id}/reduce")
    void reduceStock(@PathVariable Long id, @RequestParam int quantity);

    @Component

    class ProductClientFallback implements productClient {

        @Override

        public productResponse getProductById(Long id) {

            productResponse response = new productResponse();

            response.setName("Unknown Product");

            response.setQuantity(0);

            response.setMessage(" Product Service unavailable (fallback triggered).");

            return response;

        }

        @Override

        public void reduceStock(Long id, int quantity) {

            System.out.println(" Product Service is down — cannot reduce stock for product ID: " + id);

        }

    }



}
