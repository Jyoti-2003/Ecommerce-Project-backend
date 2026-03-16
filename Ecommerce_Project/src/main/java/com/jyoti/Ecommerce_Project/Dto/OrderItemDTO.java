package com.jyoti.Ecommerce_Project.Dto;

//**************************** Step-9 ****************************
//for Step-10 go to OrderRepository class in repository folder.

public class OrderItemDTO {
//    These three variables together describe one product information that
//    1. what the product name,
//    2. How much one costs,
//    3. How many quantity were bought.
    private String productName;
    private double productPrice;
    private int quantity;

//    -----------------------------------------------------------------------------
//here we generate constructor & getter and setter method.

    public OrderItemDTO(String productName, double productPrice, int quantity) {
        this.productName = productName;
        this.productPrice = productPrice;
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
