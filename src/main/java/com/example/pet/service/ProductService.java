package com.example.pet.service;

import com.example.pet.dto.request.ProductRequest;
import com.example.pet.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {
    ProductResponse create(ProductRequest req);

    ProductResponse getById(int id);

    List<ProductResponse> getAll();

    ProductResponse update(int id, ProductRequest req);

    void delete(int id);

}
