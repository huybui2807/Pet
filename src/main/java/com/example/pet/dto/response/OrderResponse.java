package com.example.pet.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor @NoArgsConstructor

// RESPONSE đơn hàng
public class OrderResponse {
    private Integer id;
    private String description;
    private String status;           // PENDING/PAID/...
    private BigDecimal totalAmount;  // sum(lineTotal)
    private Integer userId;
    private List<OrderItemResponse> items;
}
