package com.smartordermanagement.orderservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Paymentresponse {
    private Long id;
    private Long orderId;
    private Double amount;
    private String paymentMode;
    private String status;
    private String message;
}
