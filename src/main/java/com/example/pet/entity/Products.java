package com.example.pet.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "products")

public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private int product_id;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price", precision =  19, scale = 3)
    private BigDecimal price;

    @Column(name = "stock")
    private int stock;

    @Column(name = "original_price", precision =  19, scale = 3)
    private BigDecimal originalPrice;

    @Column(name = "category")
    private String category;

    //Relationship
    @OneToMany(mappedBy="product", cascade = CascadeType.ALL, fetch =  FetchType.EAGER)
    private List<Order_Items> orderItems;

    @OneToMany(mappedBy="product", cascade = CascadeType.ALL, fetch =  FetchType.EAGER)
    private List<Cart_Items> cartItems;

    public Products() {
    }

    public Products(int product_id, String name, String description, BigDecimal price, int stock, BigDecimal originalPrice, String category, List<Order_Items> orderItems, List<Cart_Items> cartItems) {
        this.product_id = product_id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.originalPrice = originalPrice;
        this.category = category;
        this.orderItems = orderItems;
        this.cartItems = cartItems;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<Order_Items> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<Order_Items> orderItems) {
        this.orderItems = orderItems;
    }

    public List<Cart_Items> getCartItems() {
        return cartItems;
    }

    public void setCartItems(List<Cart_Items> cartItems) {
        this.cartItems = cartItems;
    }

    public BigDecimal getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(BigDecimal originalPrice) {
        this.originalPrice = originalPrice;
    }
}
