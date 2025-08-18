package com.example.pet.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CartItemUpdateRequest {
    @NotNull
    private Integer productId;
    @NotNull @Min(0) private Integer quantity; // 0 = xoá
}
