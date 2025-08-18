package com.example.pet.entity;

import jakarta.persistence.*;


import java.util.List;

@Entity
@Table(name = "users")

public class Users {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private int user_id;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "fullname")
    private String fullName;

    @Column(name = "status")
    private String status;

    @Column(name = "role")
    private String role;

    // Relations

    //Users--Orders
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch =  FetchType.LAZY)
    private List<Orders> orders;

    // Users -- Carts
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch =  FetchType.LAZY)
    private Carts cart;

    public Users() {
    }

    public Users(int user_id, String email, String password, String fullName, String status, String role, List<Orders> orders, Carts cart) {
        this.user_id = user_id;
        this.email = email;
        this.password = password;
        this.fullName = fullName;
        this.status = status;
        this.role = role;
        this.orders = orders;
        this.cart = cart;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<Orders> getOrders() {
        return orders;
    }

    public void setOrders(List<Orders> orders) {
        this.orders = orders;
    }

    public Carts getCart() {
        return cart;
    }

    public void setCart(Carts cart) {
        this.cart = cart;
    }

    @PrePersist @PreUpdate
    private void normalize() {
        if (email != null) email = email.trim().toLowerCase();
    }
}
