package com.jyoti.Ecommerce_Project.Controller;

import com.jyoti.Ecommerce_Project.Entity.Product;
import com.jyoti.Ecommerce_Project.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.util.List;

//**************************** Step-28 ****************************
//for Step-29 go to ProductService class in Service folder.

@RestController
@RequestMapping("/products")
//@CrossOrigin("*")
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"}, allowCredentials = "true")
public class ProductController {
//    1️⃣ @Autowired
//    This tells Spring to automatically create and inject the productService object.
//    You don’t have to manually write new ProductService() — Spring does it for you.
//
//    2️⃣ ProductService productService;
//    This declares a variable named productService of type ProductService.
//    It allows the controller to call service-layer methods (like add, delete, get all, etc.).
//
//    3️⃣ @GetMapping
//    This annotation means the method below will handle HTTP GET
//    requests made to /products (or whatever path your controller has).
//    It is used to fetch data from the server.
//
//    4️⃣ public List<Product> getAllProducts()
//    This method returns a list of all products stored in the database.
//    The return type List<Product> means it will send back multiple Product objects.
//
//    5️⃣ return productService.getAllProducts();
//    Calls the service method that fetches all products from the database.
//    Whatever that service returns is sent back as the HTTP response.
//
//    6️⃣ @GetMapping("/{id}")
//    This means the method will handle GET requests like /products/5.
//    {id} is a path variable — it changes depending on which product you want.
//
//    7️⃣ public Product getProductById(@PathVariable Long id)
//    This method gets a single product based on the id given in the URL.
//    @PathVariable tells Spring to take the id from the path (/products/{id}).
//
//    8️⃣ return productService.getProductById(id);
//    Calls the service layer to find that specific product.
//    Returns it to the user.
//
//    9️⃣ @PostMapping
//    Handles HTTP POST requests to /products.
//    It is used to add a new product to the database.
//
//    🔟 public Product addProduct(@RequestBody Product product)
//    This method receives product details from the request body (JSON).
//    @RequestBody converts that JSON into a Product object automatically.
//
//    1️⃣1️⃣ return productService.addProduct(product);
//    Calls the service layer to save the new product into the database.
//    Returns the saved product (usually with its generated ID).
//
//    1️⃣2️⃣ @DeleteMapping("/{id}")
//    Handles HTTP DELETE requests to /products/{id}.
//    It is used to delete a product by its ID.
//
//    1️⃣3️⃣ public void deleteProduct(@PathVariable Long id)
//    Method that takes the product’s ID from the URL.
//    Doesn’t return anything (because it just deletes the data from the database).
//
//    1️⃣4️⃣ productService.deleteProduct(id);
//    Calls the service layer to remove that product from the database.

    @Autowired
    ProductService productService;

    @GetMapping
    public List<Product> getAllProducts()
    {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id)
    {
        return productService.getProductById(id);
    }

    @PostMapping("/add")
    public Product addProduct(@RequestBody  Product product)
    {
        return productService.addProduct(product);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id)
    {
        productService.deleteProduct(id);
    }

}
