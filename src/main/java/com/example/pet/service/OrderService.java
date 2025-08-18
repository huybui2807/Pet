package com.example.pet.service;

import com.example.pet.dto.request.OrderItemCreateRequest;
import com.example.pet.dto.response.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse create(int userId, List<OrderItemCreateRequest> req);
}
