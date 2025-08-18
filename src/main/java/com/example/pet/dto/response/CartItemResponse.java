package com.example.pet.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CartItemResponse {
    private Integer productId;
    private String  productName;
    private BigDecimal price;     // giá hiện tại của product
    private Integer quantity;
    private BigDecimal lineTotal; // price * quantity
}
