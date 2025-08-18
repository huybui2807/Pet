package com.example.pet.mapper;

import com.example.pet.dto.request.ProductRequest;
import com.example.pet.dto.response.ProductResponse;
import com.example.pet.entity.Products;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public Products toEntity(ProductRequest req) {
        Products product = new Products();
        product.setName(req.getName());
        product.setDescription(req.getDescription());
        product.setPrice(req.getPrice());
        product.setStock(req.getStock());
        product.setOriginalPrice(req.getOriginalPrice());
        product.setCategory(req.getCategory());
        return product;
    }

    public void update(Products entity, ProductRequest req) {
        if(req.getName() != null)
            entity.setName(req.getName());
        if(req.getDescription() != null)
            entity.setDescription(req.getDescription());
        if(req.getPrice() != null)
            entity.setPrice(req.getPrice());
        if(req.getStock() != null)
            entity.setStock(req.getStock());
        if(req.getOriginalPrice() != null)
            entity.setOriginalPrice(req.getOriginalPrice());
        if(req.getCategory() != null)
            entity.setCategory(req.getCategory());

    }

    public ProductResponse toResponse(Products entity) {
        ProductResponse res = new ProductResponse();
        res.setId(entity.getProduct_id());
        res.setName(entity.getName());
        res.setDescription(entity.getDescription());
        res.setPrice(entity.getPrice());
        res.setStock(entity.getStock());
        res.setOriginalPrice(entity.getOriginalPrice());
        res.setCategory(entity.getCategory());
        return res;
    }
}
