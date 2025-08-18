package com.example.pet.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data

public class CartItemAddRequest {
    @NotNull
    private Integer productId;
    @NotNull @Min(1)
    private Integer quantity;
}
