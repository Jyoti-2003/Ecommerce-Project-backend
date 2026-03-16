package com.jyoti.Ecommerce_Project.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.Hibernate;
import org.springframework.data.domain.Example;

import java.util.List;


//**************************** Step-1 ****************************
//for Step-2 go to Orders class in Entity folder.

@Entity
public class User {

//    @Id (Primary Key) =>
//    It tells JPA / Hibernate that this field is the primary key of the table.
//
//    @GeneratedValue(strategy = GenerationType.IDENTITY) =>
//    It tells the database to automatically generate the ID value.
//    The value is usually created by the database using AUTO_INCREMENT.

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;

    //**************************** Step-3 ****************************
    //for Step-4 go to Orders class in Entity folder.

//    1. private List<Orders> orders; →
//      → This means one User can have many Orders.
//      So, we are keeping a list of all orders made by that user.
//
//    2. @OneToMany(mappedBy = "user") →
//      → This tells that the relationship is one-to-many between User and Orders.
//      → The mappedBy = "user" part means the Orders table has a field called user
//      which links back to this User.
//      So the relation is controlled (owned) by the Orders class.
//      Example:-
//      In Orders class → @ManyToOne private User user;
//      In User class → @OneToMany(mappedBy = "user") private List<Orders> orders;
//
//    3. cascade = CascadeType.ALL →
//      → This means if you save, update, or delete a User,
//      the same action will automatically apply to all their related Orders.
//      Example: If you delete a User, all their Orders will also get deleted automatically.
//
//    4. @JsonIgnore →
//      It is used to hide a field when converting an object to JSON.
//      Jackson library ignores this field during JSON serialization (sending data) and
//      deserialization (receiving data).
//
//      Simple Words:
//      👉 “Don’t show this variable in JSON output.”
//      👉 “Ignore this field while sending/receiving JSON.”
//
//      Example :-
//      @JsonIgnore
//      private String password;
//      Meaning:
//      ✔ password will not appear in the API response
//      ✔ JSON → Object conversion will skip it
//      ✔ Useful for sensitive data like passwords, tokens, internal fields, etc.

//    here single user can place multiple order so we put @OneToMany annotation.
    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
//    When you fetch the user detail it will also fetch order detail , for order detail
//    we will create a class orders so we use @JsonIgnore to don't fetch the details of orders.
    @JsonIgnore
    private List<Orders> orders;



// Here we will create getter and setter method
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public List<Orders> getOrders() {
        return orders;
    }

    public void setOrders(List<Orders> orders) {
        this.orders = orders;
    }
}
