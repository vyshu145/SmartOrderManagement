package com.smartordermanagement.productservice.model;

import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor


public class ProductDto {
    private Long id;
    private String sku;
    private String name;
    private String description;
    private double price;
    private int quantity;
    private String category;


}
