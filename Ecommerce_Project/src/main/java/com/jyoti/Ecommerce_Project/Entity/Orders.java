package com.jyoti.Ecommerce_Project.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

//**************************** Step-2 ****************************
//for Step-3 go to User class in Entity folder.
@Entity
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    //**************************** Step-4 ****************************
    //for Step-5 go to OrderItem class in Entity folder.

//    1. private User user; =>
//      → This means each Order belongs to one User.
//      So, in the Orders class, we keep a reference to which user made this order.
//
//    2. @ManyToOne =>
//      → This tells that many Orders can be linked to one User.
//      Example:
//      User1 → Order1, Order2, Order3
//      All these orders belong to the same User.
//
//    3. @JsonBackReference =>
//      → This works together with @JsonManagedReference
//      or @JsonIgnore on the other side (in the User class).
//      It tells Jackson (the JSON converter) not to serialize this side again,
//      to prevent infinite looping when converting to JSON.
//      Example:
//      User → has a list of Orders
//      Orders → has a User reference
//      Without @JsonBackReference, JSON conversion could keep repeating
//      User → Orders → User → Orders forever repeating loop.

    //    An Order will be related to one User(customer) so we created a reference of User class.
//    And also, one User can place multiple Order so here we put mapping of @ManyToOne
    @ManyToOne
    @JsonBackReference
    private User user;

//------------------------------------------------------------------------------------------


//    1. private String status;
//      → This stores the current condition of the order.
//      Example values: "Pending", "Shipped", "Delivered", "Cancelled" etc.
//      It tells what stage the order is in.
//
//    2. private Date orderDate;
//      → This stores the date (and time) when the order was placed.
//      Example: 2025-10-31 or 2025-10-31 10:30 AM.

    private double totalAmount;
    private String status;
    private Date orderDate;


    //------------------------------------------------------------------------------------------
    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;

    //------------------------------------------------------------------------------------------

    // Here we will create getter and setter method
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }
}
