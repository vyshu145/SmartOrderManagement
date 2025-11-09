package com.smartordermanagement.orderservice.Client;


import com.smartordermanagement.orderservice.model.productResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(name = "productservice", url = "http://localhost:8081")
public interface productClient {

    @GetMapping("/products/{id}")
    @CircuitBreaker(name = "productService", fallbackMethod = "getDefaultProduct")
    productResponse getProductById(@PathVariable Long id);


    @PutMapping("/products/{id}/reduce")
    void reduceStock(@PathVariable Long id, @RequestParam int quantity);

}
