package com.jyoti.Ecommerce_Project.Dto;

import java.util.Date;
import java.util.List;

//We use **DTO (Data Transfer Object)** in Spring Boot to **transfer data between layers**
// of an application — usually between the **Controller**, **Service**, and **Entity** layers —
// in a **clean, safe, and efficient way**.
//
//Here’s a simple explanation 👇
//
//        ---
//
//        ### 💡 What is a DTO?
//
//A **DTO** is a simple Java class that contains only **data (fields + getters/setters)** — no business logic.
//It is mainly used to **send or receive data** in APIs instead of exposing your full Entity class.
//
//        ---
//
//        ### 🧠 Why We Use DTOs
//
//1. **To hide sensitive information**
//
//        * Example: Your `User` entity may have a `password` field, but your `UserDTO`
//        sent to the client should not include it.
//
//        2. **To simplify data for clients**
//
//        * You can send only the required fields — not everything from the database.
//   * Example: If the `Product` entity has 10 fields, but you only need 3 in the API response,
//   use a DTO with those 3 fields.
//
//3. **To separate internal logic from API**
//
//        * The Entity is linked with the database.
//   * The DTO is linked with the client (API input/output).
//        * So, changing one doesn’t break the other.
//
//        4. **To improve security and maintainability**
//
//        * Prevents direct modification of database entities through external requests.
//
//5. **To combine data from multiple sources**
//
//        * A DTO can hold data from multiple entities, making responses more meaningful to clients.
//
//---

//**************************** Step-8 ****************************
//for Step-9 go to OrderItemDTO class in Dto folder.

public class OrderDTO {

//    The variable should be same as "Orders" class variable's present in Entity folder.
    private Long id;
    private double totalAmount;
    private String status;
    private Date orderDate;

//    -----------------------------------------------------------------------------------

//    when the user make an order it will show the variable like username,email id,
//    total amount etc.
    private String username;
    private String email;

//    1. private List<OrderItemDTO> orderItems; =>
//    This means you have a list (group) that stores many OrderItemDTO objects.
//    Each OrderItemDTO represents details of one product in an order — like product
//    name, price, and quantity.
//    So this list holds all items that belong to a single order.
//    🛒 Example:-
//    If a customer orders 3 products — Pen, Notebook, and Bag —
//    then orderItemDTOS(class) will contain 3 OrderItemDTO objects (one for each product).

    private List<OrderItemDTO> orderItems;

//    --------------------------------------------------------------------------------
//here we generate constructor & getter and setter method.

    public OrderDTO(Long id, double totalAmount, String status,
                    Date orderDate,String username,String email,
                    List<OrderItemDTO> orderItems) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderDate = orderDate;
        this.username = username;
        this.email = email;
        this.orderItems = orderItems;
    }

    public OrderDTO(Long id, double totalAmount, String status,
                    Date orderDate, List<OrderItemDTO> orderItems) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderDate = orderDate;
        this.orderItems = orderItems;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<OrderItemDTO> getOrderItems() {
        return orderItems;
    }

    public void setOrderItemDTOS(List<OrderItemDTO> orderItems) {
        this.orderItems = orderItems;
    }
}
