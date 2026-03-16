package com.jyoti.Ecommerce_Project.Entity;

import jakarta.persistence.*;
import org.springframework.data.domain.Example;

//**************************** Step-5 ****************************
//for Step-6 go to Product class in Entity folder.

@Entity
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //------------------------------------------------------------------------------------------

//    1. @ManyToOne private Orders order;
//      → This means many OrderItems belong to one Order.
//      Example:
//      Order #101 has 3 items → so there will be 3 OrderItem objects,
//      all linked to the same Orders record.
//
//    2. @ManyToOne private Product product;
//      → This means many OrderItems can refer to the same Product.
//      Example:
//      Product “Laptop” can appear in many different orders.

    @ManyToOne
    private Orders order;

    @ManyToOne
    private Product product;

    private int quantity;



    // Here we will create getter and setter method
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Orders getOrder() {
        return order;
    }

    public void setOrder(Orders order) {
        this.order = order;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
