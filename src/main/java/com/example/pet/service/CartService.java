package com.example.pet.service;

import com.example.pet.dto.response.CartResponse;

public interface CartService {

    CartResponse addToCart(Integer userId, Integer productId, Integer quantity);


}
