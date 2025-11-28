package com.smartordermanagement.orderservice.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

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

    @NotEmpty(message = "Product IDs cannot be empty")
    private String productIds;

    @NotEmpty(message = "Quantities cannot be empty")
    private String quantities;

    @NotNull(message = "Total amount is required")
    @Positive(message = "Total amount must be positive")
    private Double totalAmount;

    @NotBlank(message = "Status cannot be blank")
    private String status;

    @NotBlank(message = "Payment mode cannot be blank")
    private String paymentMode;
}
