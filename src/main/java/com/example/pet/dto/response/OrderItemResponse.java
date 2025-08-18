package com.example.pet.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Data
@AllArgsConstructor @NoArgsConstructor

// RESPONSE từng dòng đơn hàng
public class OrderItemResponse {

    private Integer productId;
    private String  productName;
    private BigDecimal originalPrice; // từ products.original_price tại thời điểm đặt
    private BigDecimal price;         // giá bán chốt
    private Integer quantity;
    private BigDecimal lineTotal;     // price * quantity
}
