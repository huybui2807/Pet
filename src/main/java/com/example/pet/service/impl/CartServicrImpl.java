package com.example.pet.service.impl;

import com.example.pet.dto.response.CartResponse;
import com.example.pet.entity.Cart_Items;
import com.example.pet.entity.Carts;
import com.example.pet.entity.Products;
import com.example.pet.entity.Users;
import com.example.pet.repository.CartRepository;
import com.example.pet.repository.ProductRepository;
import com.example.pet.repository.UsersRepository;
import com.example.pet.service.CartService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CartServicrImpl implements CartService {

    private final CartRepository repo;
    private final UsersRepository usersRepo;
    private final ProductRepository productRepo;

    public CartServicrImpl(CartRepository repo, UsersRepository usersRepo, ProductRepository productRepo) {
        this.repo = repo;
        this.usersRepo = usersRepo;
        this.productRepo = productRepo;
    }

    @Override
    public CartResponse addToCart(Integer userId, Integer productId, Integer quantity) {
        // validate
        Users user = usersRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Products product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if(product.getStock() < quantity)
            throw new RuntimeException("Product out of stock");
        // kiem tra user co cart chua
        Carts userCart = repo.findByUser_id(userId);
        if(userCart == null) {
            userCart = new Carts();
            userCart.setUser(user); // set
            userCart.setCartItems(new ArrayList<>());
        }
        userCart.getCartItems().add(new Cart_Items(quantity, userCart, product));

        repo.save(userCart);
        return null;
    }

}
