package com.smartordermanagement.paymentservice.Controller;

import com.smartordermanagement.paymentservice.Entity.Payment;
import com.smartordermanagement.paymentservice.Exception.PaymentNotFoundException;
import com.smartordermanagement.paymentservice.Model.ErrorDto;
import com.smartordermanagement.paymentservice.Model.PaymentRequest;
import com.smartordermanagement.paymentservice.Model.PaymentResponse;
import com.smartordermanagement.paymentservice.Service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    /**
     * Root Endpoint - sanity check
     */
    @GetMapping("/all")
    public ResponseEntity<ErrorDto<List<PaymentResponse>>> getAllPayments() {
        List<Payment> payments = paymentService.getAllPayments();

        if (payments.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body(new ErrorDto<>(HttpStatus.NO_CONTENT.value(),
                            "No payments found", null));
        }

        List<PaymentResponse> responseList = payments.stream()
                .map(payment -> new PaymentResponse(
                        payment.getId(),
                        payment.getOrderId(),
                        payment.getPaymentMode(),
                        payment.getAmount(),
                        payment.getStatus()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                new ErrorDto<>(HttpStatus.OK.value(),
                        "Payments retrieved successfully", responseList)
        );
    }
    /**
     * POST /payments — process a payment
     */
    @PostMapping
    public ResponseEntity<PaymentResponse> processPayment(@RequestBody @Valid PaymentRequest request) {
        Payment payment = paymentService.processPayment(request);

        PaymentResponse response = new PaymentResponse(
                payment.getId(),
                payment.getOrderId(),
                payment.getPaymentMode(),
                payment.getAmount(),
                payment.getStatus()
        );

        if ("FAILED".equalsIgnoreCase(payment.getStatus())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        return ResponseEntity.ok(response);
    }
    /**
     * GET /payments/{id} — fetch a payment by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getPaymentById(@PathVariable Long id) {
        Payment payment = paymentService.getPaymentById(id);
        if (payment == null) {
            throw new PaymentNotFoundException("Payment not found with this id: " + id);
        }

        PaymentResponse response = new PaymentResponse(
                payment.getId(),
                payment.getOrderId(),
                payment.getPaymentMode(),
                payment.getAmount(),
                payment.getStatus()
        );

        return ResponseEntity.ok(response);
    }


    @GetMapping
    public String healthCheck() {
        return "Payment Service is UP and running!";
    }
}