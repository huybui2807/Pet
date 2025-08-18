package com.example.pet.service.impl;

import com.example.pet.dto.request.OrderItemCreateRequest;
import com.example.pet.dto.response.OrderResponse;
import com.example.pet.entity.Order_Items;
import com.example.pet.entity.Orders;
import com.example.pet.entity.Products;
import com.example.pet.entity.Users;
import com.example.pet.repository.OrderRepository;
import com.example.pet.repository.ProductRepository;
import com.example.pet.repository.UsersRepository;
import com.example.pet.service.OrderService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repo;
    private final UsersRepository userRepo;
    private final ProductRepository productRepo;

    public OrderServiceImpl(OrderRepository repo, UsersRepository userRepo, ProductRepository productRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
        this.productRepo = productRepo;
    }

    @Override
    public OrderResponse create(int userId, List<OrderItemCreateRequest> req) {

        Users user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Integer> productIds = new ArrayList<>();
        for(OrderItemCreateRequest item : req) {
            productIds.add(item.getProductId());
        }

        List<Products> products = productRepo.findByproduct_idIn(productIds);

        if(req.size() != products.size()) {
            throw new RuntimeException("Invalid request");
        }
        BigDecimal totalAmount = BigDecimal.ZERO;

        for(OrderItemCreateRequest item : req) {
            Products product = products.stream()
                    .filter(p -> p.getProduct_id() == item.getProductId())
                    .findFirst().get();

            if(product.getStock() < item.getQuantity()){
                throw new RuntimeException("Product out of stock");
            }
            totalAmount = totalAmount.add(product.getPrice() .multiply(new BigDecimal(item.getQuantity())));
        }
        Orders order = new Orders();
        order.setDescription("New order");
        order.setStatus("INITIALIZED");
        order.setUser(user);
        order.setTotal_amount(totalAmount);

        order.setOrderItems(new ArrayList<>());
        for(OrderItemCreateRequest item : req) {
            Products product = products.stream()
                    .filter(p -> p.getProduct_id() == item.getProductId())
                    .findFirst().get();
            order.getOrderItems().add(new Order_Items(product.getOriginalPrice(), product.getPrice(), order, product));
        }

        repo.save(order);


        return null;

        // validate, create, insert, update
    }
}
