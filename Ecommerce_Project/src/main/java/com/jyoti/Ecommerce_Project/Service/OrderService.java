package com.jyoti.Ecommerce_Project.Service;

import com.jyoti.Ecommerce_Project.Dto.OrderDTO;
import com.jyoti.Ecommerce_Project.Dto.OrderItemDTO;
import com.jyoti.Ecommerce_Project.Entity.OrderItem;
import com.jyoti.Ecommerce_Project.Entity.Orders;
import com.jyoti.Ecommerce_Project.Entity.Product;
import com.jyoti.Ecommerce_Project.Entity.User;
import com.jyoti.Ecommerce_Project.Repository.OrderRepository;
import com.jyoti.Ecommerce_Project.Repository.ProductRepository;
import com.jyoti.Ecommerce_Project.Repository.UserRepository;
import org.aspectj.apache.bcel.classfile.Unknown;
import org.aspectj.lang.annotation.After;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

//**************************** Step-21 ****************************
//for Step-22 go to OrderController class in Controller folder line 38.
@Service
public class OrderService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

//👉This method is used to place an order for a user.
    public OrderDTO placeOrder(Long userId, Map<Long, Integer> productQuantity, double totalAmount) {
//        👉 It checks if the user exists in the database or not by the user ID.
//        If the user exist, it will return a user object.
//        If not found, it throws an error “User Not Found”.
//        And also we use lamda function here that will be present in "JAVA8"
        User user=userRepository.findById(userId)
                    .orElseThrow(()->new RuntimeException("User Not Found"));

        //------------------------------------------------------------------------------------------
//        👉 It makes a new order for that user, sets the date, status as Pending, and total price.
        Orders order=new Orders();
//        Set which user placed this order.
        order.setUser(user);
//        Set the current date and time as the order date.
        order.setOrderDate(new Date());
//        Set the status of the order as “Pending” (meaning not completed yet).
        order.setStatus("Pending");
//        Set the total price of the order.
        order.setTotalAmount(totalAmount);

        //------------------------------------------------------------------------------------------
//        👉 These lists will store all the products added to the order.
//        → Create an empty list to store OrderItem objects.
//        (This list will hold the actual items[product] in an order.)
        List<OrderItem> orderItems=new ArrayList<>();
//        → Create another empty list to store OrderItemDTO objects.
//        (DTO means Data Transfer Object → used to send data between backend & frontend.)
        List<OrderItemDTO> orderItemDTOS=new ArrayList<>();

        //------------------------------------------------------------------------------------------
//        👉 It goes through every product ID and quantity the user wants to buy.

//        → Go through every productId and quantity the user selected.
        for(Map.Entry<Long,Integer> entry:productQuantity.entrySet())
        {
//            → It checks if the product exists get it. If not, it throws an error “Product not found”.
            Product product=productRepository.findById(entry.getKey())
                    .orElseThrow(()->new RuntimeException("Product not found"));

//      → Make one order item for this product.
            OrderItem orderItem=new OrderItem();
//      → which order it belongs to
            orderItem.setOrder(order);
//      → which product it is
            orderItem.setProduct(product);
//      → how many units of that product
            orderItem.setQuantity(entry.getValue());
//      → Add these items[product] to the final order
            orderItems.add(orderItem);

//      → Create simple data (name, price, quantity) to show to the user on the UI.
//      → In an empty arrayList[orderItemDTOS] we add a OrderItemDTO object to the list who can hold
//        the values like => name,price,quantity of that product.
            orderItemDTOS.add(new OrderItemDTO(product.getName(),product.getPrice(),entry.getValue()));
        }

        //------------------------------------------------------------------------------------------
//      → Attach the list of all products (order items) to the main order.
        order.setOrderItems(orderItems);
//      → Store the order permanently in the database.
//      → After saving it will return :
//      1. it gets an ID,
//      2. items are stored,
//      3. date & total amount are recorded.
        Orders saveOrder=orderRepository.save(order);

//      → Prepare a simple object containing order details to send back to the frontend/UI.
//       →The OrderDTO includes:
//       1. Order ID
//       2. Total price
//       3. Order status (e.g., Pending)
//       4. Order date
//       5. List of ordered products with name, price, quantity (DTO list)
        return new OrderDTO(saveOrder.getId(), saveOrder.getTotalAmount()
                ,saveOrder.getStatus(),saveOrder.getOrderDate(),orderItemDTOS);
    }




//    -----------------------------------------------------------------------------------------
    //**************************** Step-23 ****************************
//for Step-24 go to OrderRepository class in Repository folder.

    public List<OrderDTO> getAllOrders() {

        //**************************** Step-25 ****************************
//for Step-26 go to OrderController class in Controller folder line 51.
//        👉 This calls the database and gets a list of all orders, including the user
//        information for each order.
        List<Orders> orders=orderRepository.findAllOrdersWithUser();

//      🔄 1. orders.stream() =>
//      → Take the list of orders and turn it into a stream (a way to process elements one by one).
//
//      🔁 2. map(this::convertToDTO) =>
//      → For every order in the list:
//       1. call the method convertToDTO(order)
//       2. convert each Orders object → OrderDTO object
//       (Just like converting each raw order to a cleaner version for UI.)
//
//      📥 3. collect(Collectors.toList()) =>
//      → After converting all orders, gather them back into a List.
        return orders.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

//    -------------------------------------------------------------------------------------------------
//
    private OrderDTO convertToDTO(Orders orders) {

//        1️⃣ orders.getOrderItems()
//          → Get all the items inside the order
//                (like all products the customer bought).
//
//        2️⃣ .stream()
//          → Start processing each item one by one.
//
//        3️⃣ .map(item -> new OrderItemDTO(...))
//        For every order item:
//        1. take the product name
//        2. take the product price
//        3. take the quantity
//         …and create a new OrderItemDTO object.
//        (DTO = simple format to send data to frontend.)
//
//        4️⃣ .collect(Collectors.toList())
//          → Gather all created DTO objects into a List.
       List<OrderItemDTO> orderItems=orders.getOrderItems().stream().map(item -> new OrderItemDTO(
                item.getProduct().getName(),
                item.getProduct().getPrice(),
                item.getQuantity())).collect(Collectors.toList());

//        1️⃣ Create a new OrderDTO
//          → You are returning a DTO that contains all important order details.
//
//        2️⃣ Fill in basic order info
//        1. orders.getId() → Order ID
//        2. orders.getTotalAmount() → Total price
//        3. orders.getStatus() → Status (Pending, Completed, etc.)
//        4. orders.getOrderDate() → Date of the order
//
//        3️⃣ Use of conditional operator (?:)
//        You are checking if user exists in the order:
//
//          ✔ If user is NOT null
//        Use their actual:
//        Name
//        Email
//
//          ❌ If user is null
//        Return:
//        "Unknown" for name
//        "Unknown" for email
//
//        Simple meaning:
//         “If the order has a user, show user details.
//        If not, write ‘Unknown’.”
//
//        4️⃣ Add order items list
//        orderItems → The list of all ordered products (DTO format).
       return  new OrderDTO(
               orders.getId(),
               orders.getTotalAmount(),
               orders.getStatus(),
               orders.getOrderDate(),

//               This is the use if conditional operator.
               orders.getUser() != null ? orders.getUser().getName() : "Unknown",
               orders.getUser() != null ? orders.getUser().getEmail(): "Unknown",
               orderItems
       );
    }

    //**************************** Step-27 ****************************
//for Step-28 go to ProductController class in Controller folder.

//    1️⃣ public List<OrderDTO> getOrderByUser(Long userId)
//    This defines a method named getOrderByUser.
//    It takes one input — a userId (of type Long).
//    It will return a list of OrderDTO objects (a data transfer form of orders).
//
//    2️⃣ Optional<User> userOp = userRepository.findById(userId);
//    This line searches for a user in the database using the given userId.
//    The result is wrapped in an Optional<User> (which may or may not contain a user).
//    userRepository is likely a JPA repository that connects to your database.
//
//    3️⃣ if (userOp.isEmpty())
//    This checks if the user was not found in the database.
//    If userOp has no value, it means no user exists with that ID.
//
//    4️⃣ throw new RuntimeException("user not found");
//    If the user doesn’t exist, the code stops and throws an error message:
//            "user not found".
//    This prevents the program from continuing with invalid data.
//
//    5️⃣ User user = userOp.get();
//    This extracts the actual User object from the Optional.
//    Now user contains the data of the found user.
//
//    6️⃣ List<Orders> orderList = orderRepository.findByUser(user);
//    This line fetches all orders that belong to the given user from the database.
//    It stores them in a list called orderList.
//    orderRepository is likely another JPA repository linked to the Orders table.
//
//    7️⃣ return orderList.stream().map(this::convertToDTO).collect(Collectors.toList());
//    This line converts each Orders object into an OrderDTO (a simplified data object).
//    .stream() turns the list into a stream for processing that means one by one.
//    .map(this::convertToDTO) applies the convertToDTO method to each order.
//    .collect(Collectors.toList()) gathers the converted DTOs back into a list.
//    Finally, the method returns the list of OrderDTO objects.

    public List<OrderDTO> getOrderByUser(Long userId) {
        Optional<User> userOp=userRepository.findById(userId);

        if(userOp.isEmpty())
        {
            throw new RuntimeException("user not found");
        }
        User user=userOp.get();
        List<Orders> orderList=orderRepository.findByUser(user);
        return orderList.stream().map(this::convertToDTO).collect(Collectors.toList());
    }
}
