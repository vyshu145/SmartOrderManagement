package com.smartordermanagement.orderservice.entity;
import jakarta.persistence.*;

import lombok.*;



@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productIds;
    private String quantities;
    private Double totalAmount;
    private String status;
    private String paymentMode;
}


