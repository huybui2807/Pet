package com.example.pet.service.impl;

import com.example.pet.dto.request.ProductRequest;
import com.example.pet.dto.response.ProductResponse;
import com.example.pet.entity.Products;
import com.example.pet.mapper.ProductMapper;
import com.example.pet.repository.ProductRepository;
import com.example.pet.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;
    private final ProductMapper mapper;

    public ProductServiceImpl(ProductMapper mapper, ProductRepository repo) {
        this.mapper = mapper;
        this.repo = repo;
    }

    @Override
    public ProductResponse create(ProductRequest req) {
        String name = req.getName().trim().toLowerCase();
        if(repo.findByName(req.getName()) != null){
            throw new RuntimeException("Product already exists");
        }
        Products product = mapper.toEntity(req);
        product.setName(name);
        try{
            Products saved = repo.save(product);
            return mapper.toResponse(saved);
        }catch (Exception e){
            throw new RuntimeException("Product already exists");
        }
    }

    @Override
    public ProductResponse getById(int id) {
        if(id <= 0) {
            throw new RuntimeException("Product not found");
        }
        Products product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return mapper.toResponse(product);
    }

    @Override
    public List<ProductResponse> getAll() {
        return repo.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public ProductResponse update(int id, ProductRequest req) {
        Products product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        mapper.update(product, req);
        return mapper.toResponse(product);
    }

    @Override
    public void delete(int id) {
        Products product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        repo.delete(product);

    }
}
