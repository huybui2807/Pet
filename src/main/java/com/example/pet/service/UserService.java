package com.example.pet.service;

import com.example.pet.dto.request.UserRequest;
import com.example.pet.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse create(UserRequest req);
    UserResponse getById(int id);

    List<UserResponse> getAll();

    UserResponse update(int id, UserRequest req);

    void delete(int id);
}
