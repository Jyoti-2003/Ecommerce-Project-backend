package com.jyoti.Ecommerce_Project.Controller;

import com.jyoti.Ecommerce_Project.Entity.User;
import com.jyoti.Ecommerce_Project.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.util.List;

//**************************** Step-13 ****************************
//for Step-14 go to UserService class in Service folder.

// @RestController =>
//  This tells Spring Boot that this class is a controller which will handle web requests
//  (API calls like = get,put,post,delete request from browser)
//  and send data (JSON) as a response — not HTML pages.
//  It is used to create REST APIs.
//
// @RequestMapping("/users") =>
//  This means all the URLs starting with /users will be handled inside this controller.
//
// @CrossOrigin =>
//  It allows your backend (Spring Boot) to accept requests from a different
//  origin (like another domain, port, or "frontend app").
//  It is used to fix the CORS (Cross-Origin Resource Sharing) problem.

@RestController
@RequestMapping("/users")
@CrossOrigin("*")

public class UserController {
//    @Autowired private UserService userService; =>
//    This line automatically creates and connects (injects) an object of UserService class.
//    It means you can use userService here without manually creating it using "new" keyword.
//    Spring Boot handles it for you.

//    @PostMapping("/register") =>
//    This tells Spring Boot that the method below will handle HTTP POST
//    requests coming to the URL /register.
//    It’s usually used when someone sends data(JSON) to create a new user from the browser or user side.

//    public User requestUser(@RequestBody User user) =>
//    This method receives a User object from the request body (the data sent
//    from the client, like a registration form).
//    The @RequestBody tells Spring Boot to convert the incoming JSON data into a
//    User Java object automatically to store the data easily in the database.

//    return userService.registerUser(user); =>
//    This calls the registerUser() method from the UserService class to
//    save or register the user in the database.
//    Then it returns the saved user as a response.

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User requestUser(@RequestBody User user)
    {
        return userService.registerUser(user);
    }

//    --------------------------------------------------------------------

    @PostMapping("/login")
    public User loginUser(@RequestBody User user)
    {
//        return userService.loginUser(user.getEmail(), user.getPassword()); =>
//        This calls a method from UserService to check the user’s email and
//        password in the database.
//        If the details are correct, it returns the user’s information.
//        If not, it usually returns an error or null (depending on how you
//        wrote loginUser()).
        return userService.loginUser(user.getEmail(),user.getPassword());
    }

    //**************************** Step-16 ****************************
//for Step-17 go to UserService class in Service folder line-62.

//    @GetMapping → This means the method will run when someone sends a GET request to the API
//    (used to fetch data).
//
//    public List<User> getAllUser() → This method returns a list of all users.
//
//    return userService.getAllUser(); → It calls a function from the userService class that
//    actually fetches all the user records (probably from the database).

    @GetMapping
    public List<User> getAllUser()
    {
        return userService.getAllUser();
    }

}
