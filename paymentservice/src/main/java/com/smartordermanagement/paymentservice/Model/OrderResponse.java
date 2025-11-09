package com.smartordermanagement.paymentservice.Model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {
    private Long id;
    private String productIds;
    private String quantities;
    private Double totalAmount;
    private String status;
    private String paymentMode;
}
