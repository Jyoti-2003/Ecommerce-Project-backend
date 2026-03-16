package com.jyoti.Ecommerce_Project.Service;

import com.jyoti.Ecommerce_Project.Entity.Product;
import com.jyoti.Ecommerce_Project.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;
import java.util.Optional;

//**************************** Step-29 ****************************
//for Step-30 go to Mysql work bench go to EcommerceProject run the query(that you are copy from the
// telegram this query contain some product details ) you write.
//After that Go to Postman and see the testing all API's.
@Service
public class ProductService {

//    1️⃣ @Autowired
//    This tells Spring Boot to automatically create and inject
//    an object of ProductRepository into this service class.
//    So, you don’t have to write new ProductRepository() manually.
//
//    2️⃣ ProductRepository productRepository;
//    This declares a variable named productRepository of type ProductRepository.
//    It’s used to talk to the database and perform CRUD (Create, Read, Update, Delete) operations.
//
//   3️⃣ public List<Product> getAllProducts() { ... }
//    This method is used to fetch all products from the database.
//    It returns a list containing all Product records.
//
//   4️⃣ return productRepository.findAll();
//    Calls the built-in JPA method findAll() which retrieves every product from the database table.
//    Returns that list to whoever calls this method (like your controller).
//
//   5️⃣ public Product getProductById(Long id) { ... }
//    This method is used to find a single product by its id.
//
//   6️⃣ return (Product) productRepository.getProductById(id).orElse(null);
//    Calls getProductById(id) from the repository to search for the product.
//    It returns an Optional (which might be empty if the product doesn’t exist).
//    .orElse(null) means: if not found, return null.
//     (Product) casts the returned object to Product.
//     ⚠️ Note: this cast suggests your repository method might return an Optional<Object> —
//     you can fix this by making it return Optional<Product> in your repository.
//
//    7️⃣ public Product addProduct(Product product) { ... }
//    This method is used to save or add a new product to the database.
//    It takes a Product object as input.
//
//    8️⃣ return productRepository.save(product);
//    Calls the JPA save() method, which stores the product in the database.
//    If it’s a new product, it adds it; if it already exists, it updates it.
//    Returns the saved product (with generated ID if new).
//
//    9️⃣ public void deleteProduct(Long id) { ... }
//    This method is used to delete a product from the database using its ID.
//
//    🔟 productRepository.deleteById(id);
//    Calls JPA’s deleteById() method, which removes the record with that ID from the database.

    @Autowired
    ProductRepository productRepository;

    public List<Product> getAllProducts() {
       return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
