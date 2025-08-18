package com.example.pet.service;

import com.example.pet.dto.response.CartItemResponse;

public interface CartItemService {
    CartItemResponse create(int cartId, int productId, int quantity);

    CartItemResponse update(Integer userId, Integer productId, Integer quantity);

    void delete(int cartId, int productId);
}
