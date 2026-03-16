package com.jyoti.Ecommerce_Project.Repository;

import com.jyoti.Ecommerce_Project.Dto.OrderDTO;
import com.jyoti.Ecommerce_Project.Entity.Orders;
import com.jyoti.Ecommerce_Project.Entity.User;
import org.hibernate.annotations.processing.SQL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.swing.*;
import javax.xml.crypto.Data;
import java.util.List;

//**************************** Step-10 ****************************
//for Step-11 go to ProductRepository class in Repository folder.

//  @Repository =>
//      👉 This tells Spring that this interface is used to interact with the database.
//      Spring will automatically create the code to save, update, delete, and fetch data.
//
//  public interface OrderRepository extends JpaRepository<Orders, Long> =>
//      👉 This creates a repository for the Orders table/entity.
//      👉 It gives you many built-in database methods without writing SQL, such as:
//
//      save() → to insert/update data
//      findById() → to get a record
//      findAll() → to get all records
//      deleteById() → to delete a record
//
//  <Orders, Long> means =>
//      Orders = the Entity class
//      Long = type of the primary key (ID)

//  ✅ What is JpaRepository?
//
//      JpaRepository is a Spring Data JPA interface that gives you ready-made database operations so you don’t have to write SQL .
//      You use it like this:
//      public interface OrderRepository extends JpaRepository<Orders, Long> {
//      }
//
//  🧠 Simple Meaning
//      👉 It provides built-in CRUD methods such as:
//      save() → insert/update
//      findById() → get one record
//      findAll() → get all records
//      deleteById() → delete
//
//      👉 You don’t write SQL
//      Spring generates everything automatically.
//
//      👉 It connects your Entity to the database easily.
@Repository
public interface OrderRepository extends JpaRepository<Orders,Long> {

    //**************************** Step-24 ****************************
//for Step-25 go to OrderService class in Service folder line 86.

//    @Query(...) → This tells Spring Data JPA to use a custom query (written manually)
//    instead of generating one automatically.
//
//    "select * from Orders o join FETCH o.user" →
//    This means:
//      “Select all orders and also fetch (load) the user details connected to each order.”
//
//    join FETCH → It loads both Orders and their related User data together in a single query
//    (to avoid extra database calls — known as lazy loading).
//
//    List<OrderDTO> → The result will be a list of OrderDTO objects containing order and user information.

    @Query("SELECT o FROM Orders o JOIN FETCH o.user")
    List<Orders> findAllOrdersWithUser();

    List<Orders> findByUser(User user);
}
