package com.smartordermanagement.orderservice.model;

import lombok.*;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {

    private List<OrderItem> items;
    private String paymentMode;
}
