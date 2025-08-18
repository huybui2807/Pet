package com.example.pet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "cart_items")

public class Cart_Items {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id")
    private int cart_items_id;

    @Column(name = "quantity")
    private int quantity;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    private Carts cart;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Products product;

    public Cart_Items() {
    }

    public Cart_Items(int quantity, Carts cart, Products product) {
        this.quantity = quantity;
        this.cart = cart;
        this.product = product;


    }

    public Cart_Items(int cart_items_id, int quantity, Carts cart, Products product) {
        this.cart_items_id = cart_items_id;
        this.quantity = quantity;
        this.cart = cart;
        this.product = product;
    }

    public int getCart_items_id() {
        return cart_items_id;
    }

    public void setCart_items_id(int cart_items_id) {
        this.cart_items_id = cart_items_id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Carts getCart() {
        return cart;
    }

    public void setCart(Carts cart) {
        this.cart = cart;
    }

    public Products getProduct() {
        return product;
    }

    public void setProduct(Products product) {
        this.product = product;
    }
}
