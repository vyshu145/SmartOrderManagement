package com.smartordermanagement.paymentservice.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.smartordermanagement.paymentservice.Model.OrderResponse;

import java.util.Map;

@FeignClient(name = "orderservice", url = "http://localhost:8082")
public interface OrderClient {

    @GetMapping("/orders/{id}")
   OrderResponse getOrderById(@PathVariable Long id);
}
