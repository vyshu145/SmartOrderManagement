package com.smartordermanagement.orderservice.model;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequest {
    private Long orderId;
    private Double amount;
    private String paymentMode;
    //private String status;


}
