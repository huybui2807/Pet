package com.example.pet.service.impl;

import com.example.pet.dto.response.CartItemResponse;
import com.example.pet.entity.Cart_Items;
import com.example.pet.entity.Carts;
import com.example.pet.entity.Products;
import com.example.pet.entity.Users;
import com.example.pet.repository.CartItemRepository;
import com.example.pet.repository.CartRepository;
import com.example.pet.repository.ProductRepository;
import com.example.pet.repository.UsersRepository;
import com.example.pet.service.CartItemService;
import com.example.pet.service.CartService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CartItemServiceImpl implements CartItemService {

    private final CartItemRepository repo;
    private final ProductRepository productRepo;
    private final CartRepository cartRepo;
    private final UsersRepository userRepo;



    public CartItemServiceImpl(CartItemRepository repo, ProductRepository productRepo, CartRepository cartRepo, UsersRepository userRepo) {
        this.repo = repo;
        this.productRepo = productRepo;
        this.cartRepo = cartRepo;
        this.userRepo = userRepo;
    }

    @Override
    public CartItemResponse create(int cartId, int productId, int quantity) {
        // kiem tra Cart co ton tai hay khong qua Cart_id
        Carts cart = cartRepo.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        // kiem tra Product co ton tai hay khong qua Product_id
        Products product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // quantity mà nhỏ hợn 1 là ko có item nào trong gior hàng
        if(quantity < 1) throw new RuntimeException("Quantity must be greater than or equal to 1");

        // Tìm có item nào trong giỏ hàng không
        Cart_Items item = repo.findByCart_idAndProduct_id(cartId, productId)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        //Tính số lượng (Quantity)
        int currentQuantity = (item == null) ? 0 : item.getQuantity();
        int newQuantity = currentQuantity + quantity;

        //Kiem tra so luong ton kho
        if(newQuantity > product.getStock()) throw new RuntimeException("Product out of stock");

        // Tao moi va cập nhật Cart_item
        if(item == null) {
            item = new Cart_Items();
            item.setQuantity(newQuantity);
            item.setCart(cart);
            item.setProduct(product);
        } else {
            item.setQuantity(newQuantity);
        }
        Cart_Items saved = repo.save(item);


        return null;
    }

    @Override
    public CartItemResponse update(Integer userId, Integer productId, Integer quantity) {

        // Kiểm tra user và product có tồn tại hay không

        if(!userRepo.existsById(userId)) throw new RuntimeException("User not found");
        if(!productRepo.existsById(productId)) throw new RuntimeException("Product not found");

        //Lay cart_id tu user ( tranh NPE)
        Users user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Carts cart = user.getCart();
        if(cart == null ) throw new RuntimeException("User not found");


        // Kiểm tra quantity nhập vào có hợp lệ không
        if(quantity == null || quantity < 1)
            throw new RuntimeException("Quantity must be greater than or equal to 1");

        // update Quantity
        int currentQuantity = repo.updateQuantity(cart.getCart_id(), productId, quantity);
        if (currentQuantity == 0) throw new RuntimeException("Item not found");








        return null;
    }

    @Override
    public void delete(int cartId, int productId) {

    }
}
