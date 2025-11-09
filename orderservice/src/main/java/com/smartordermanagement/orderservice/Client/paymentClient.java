package com.smartordermanagement.orderservice.Client;

import com.smartordermanagement.orderservice.model.PaymentRequest;
import com.smartordermanagement.orderservice.model.Paymentresponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "paymentservice", url = "http://localhost:8083")
public interface paymentClient {

    @PostMapping("/payments")
    @CircuitBreaker(name = "paymentService", fallbackMethod = "fallbackPayment")
    Paymentresponse processPayment(@RequestBody PaymentRequest request);

    default Paymentresponse fallbackPayment(PaymentRequest request, Throwable throwable) {
        Paymentresponse response = new Paymentresponse();
        response.setOrderId(request.getOrderId());
        response.setPaymentMode(request.getPaymentMode());
       // response.setAmount(0.0);
        response.setStatus("FAILED");
        return response;
    }
}
