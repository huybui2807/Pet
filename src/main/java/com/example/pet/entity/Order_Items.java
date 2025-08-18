package com.example.pet.entity;

import jakarta.persistence.*;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Order_Items {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_items_id")
    private int order_items_id;

    @Column(name = "original_price", precision =  19, scale = 3)
    private BigDecimal original_price;

    @Column(name = "price", precision =  19, scale = 3)
    private BigDecimal price;

    //Relationship
    //Order_Item -- Orders
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Orders order;


    @ManyToOne
    @JoinColumn(name = "product_id")
    private Products product;

    public Order_Items(BigDecimal original_price, BigDecimal price, Orders order, Products product) {
        this.original_price = original_price;
        this.price = price;
        this.order = order;
        this.product = product;
    }
}
