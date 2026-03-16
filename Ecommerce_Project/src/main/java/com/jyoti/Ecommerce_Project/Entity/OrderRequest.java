package com.jyoti.Ecommerce_Project.Entity;

import org.springframework.data.domain.Example;

import java.util.Map;

//**************************** Step-7 ****************************
//for Step-8 go to OrderDTO class in Dto folder.
public class OrderRequest {

//    1. private Map<Long, Integer> productQuantity;
//      This means you have a map (like a list of pairs) that stores:
//      Product ID (Long) → as the key
//      Quantity (Integer) → as the value
//      Example: {101 → 2, 102 → 5} means product id 101 has 2 pieces,
//      and product id 102 has 5 pieces.
//
//    2. private double totalAmount;
//      This means you have a variable to store the total price or cost
//      of all products in the order.
//      Example: If total bill is ₹500.75, then totalAmount = 500.75;

    private Map<Long,Integer> productQuantity;
    private double totalAmount;

//    ------------------------------------------------------------------------------
// Here we will create getter and setter method
    public Map<Long, Integer> getProductQuantity() {
        return productQuantity;
    }

    public void setProductQuantity(Map<Long, Integer> productQuantity) {
        this.productQuantity = productQuantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
