package com.example.pet.repository;

import com.example.pet.entity.Cart_Items;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<Cart_Items, Integer>  {

    Optional<Cart_Items> findByCart_idAndProduct_id(Integer cartId, Integer productId);

    @Query("SELECT ci " +
            "FROM Cart_Items ci " +
            "join fetch ci.cart c " +
            "join fetch ci.product p " +
            "WHERE c.cart_id = :cartId " +
            "AND p.product_id = :productId")
    Optional<Cart_Items> findItemInCart(Integer cartId, Integer productId);



    @Query("SELECT ci " +
            "FROM Cart_Items ci " +
            "JOIN ci.cart c " +
            "JOIN c.user u " +
            "JOIN FETCH ci.product p " +
            "WHERE u.user_id =:userId " +
            "AND p.product_id =:productId")
    Optional<Cart_Items> findItemOfUser(Integer userId, Integer productId);


    @Modifying(clearAutomatically = true, flushAutomatically = true)
@Query("UPDATE Cart_Items ci " +
        "SET ci.quantity = :qty " +
        "WHERE ci.cart.cart_id = :cart_id " +
        "AND ci.product.product_id =:product_id")
    int updateQuantity(Integer cartId, Integer productId, Integer qty);




}



