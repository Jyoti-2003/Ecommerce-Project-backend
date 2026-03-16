package com.jyoti.Ecommerce_Project.Controller;

//**************************** Step-20 ****************************
//for Step-21 go to OrderService class in Service folder.

import com.jyoti.Ecommerce_Project.Dto.OrderDTO;
import com.jyoti.Ecommerce_Project.Entity.OrderRequest;
import com.jyoti.Ecommerce_Project.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired
    private OrderService orderService;

//    @PathVariable Long userId → takes the user ID from the URL.
//
//    @RequestBody OrderRequest orderRequest → takes the order details (like quantity and total amount)
//    from the request body in JSON format from the browser or client.
//
//    orderService.placeOrder(...) → calls the service layer to actually place the order in the system.
//
//    return orderService.placeOrder(...) → returns the order details (as OrderDTO) after placing the order.


    @PostMapping("/place/{userId}")
    public OrderDTO placeOrder(@PathVariable Long userId, @RequestBody OrderRequest orderRequest)
    {
        return orderService.placeOrder(userId,orderRequest.getProductQuantity(),orderRequest.getTotalAmount());
    }

//    ----------------------------------------------------------------------------

//**************************** Step-22 ****************************
//for Step-23 go to OrderService class in Service folder line 38.

    @GetMapping("/all-orders")
    public List<OrderDTO> getAllOrders()
    {
        return orderService.getAllOrders();
    }

    //**************************** Step-26 ****************************
//for Step-27 go to OrderService class in Service folder line 138.
    @GetMapping("/user/{userId}")
    public List<OrderDTO> getOrderByUser(@PathVariable Long userId)
    {
        return orderService.getOrderByUser(userId);
    }
}
