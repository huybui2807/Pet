package com.example.pet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@Entity
public class Carts {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_id")
    private int cart_id;

    @OneToMany(mappedBy ="cart", cascade = CascadeType.ALL, fetch =  FetchType.LAZY)
    private List<Cart_Items> cartItems;

    //Carts--Users
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private Users user;


    public Carts() {
    }

    public Carts(int cart_id, List<Cart_Items> cartItems, Users user) {
        this.cart_id = cart_id;
        this.cartItems = cartItems;
        this.user = user;
    }

    public int getCart_id() {
        return cart_id;
    }

    public void setCart_id(int cart_id) {
        this.cart_id = cart_id;
    }

    public List<Cart_Items> getCartItems() {
        return cartItems;
    }

    public void setCartItems(List<Cart_Items> cartItems) {
        this.cartItems = cartItems;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }
}
