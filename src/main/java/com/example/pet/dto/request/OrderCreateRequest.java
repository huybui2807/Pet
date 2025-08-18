package com.example.pet.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

// Tạo đơn hàng
@Data
public class OrderCreateRequest {
    @NotNull
    private Integer userId;

    private String description;

    @NotEmpty
    private List<OrderItemCreateRequest> items;
}
