package com.smartordermanagement.orderservice.Client;

import com.smartordermanagement.orderservice.model.PaymentRequest;
import com.smartordermanagement.orderservice.model.Paymentresponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "paymentservice")
public interface paymentClient {

    @PostMapping("/payments")
    Paymentresponse processPayment(@RequestBody PaymentRequest request);

    @Component
    public class PaymentClientFallback implements paymentClient {

        @Override
        public Paymentresponse processPayment(PaymentRequest paymentRequest) {
            Paymentresponse response = new Paymentresponse();
            response.setStatus("FAILED");
            response.setMessage(" Payment Service unavailable (fallback triggered). Please try again later.");
            return response;
        }

    }
}
