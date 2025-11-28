package com.smartordermanagement.orderservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class productResponse {
    private Long id;
    private String sku;
    private String name;
    private String description;
    private Double price;
    private Integer quantity;
    private String category;
    private String message;


}