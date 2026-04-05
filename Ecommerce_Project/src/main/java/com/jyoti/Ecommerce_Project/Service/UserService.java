package com.jyoti.Ecommerce_Project.Service;

import com.jyoti.Ecommerce_Project.Entity.User;
import com.jyoti.Ecommerce_Project.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

//**************************** Step-14 ****************************
//for Step-15 go to UserRepository class in Repository folder.
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
//    This method is used to save a new user in the database.
//    It takes a User object (with details like name, email, password, etc.) as input.
//    userRepository.save(user) tells Spring Boot to store that user in the database table.
//    The save() method also returns the saved user (including things like the generated ID).

    public User registerUser(User user) {
        System.out.println("user added successfully");
        return userRepository.save(user);
    }

//    ----------------------------------------------------------------------------------

//    public User loginUser(String email, String password) { =>
//        This method takes email and password as inputs (from the login form).

//     User user = userRepository.findByEmail(email); =>
//        This line searches the database to find a user whose email matches the one entered.
//        If found, it stores that user’s details in the user variable.
//        If not found, user will be null.
//
//      if (user != null && user.getPassword().equals(password)) { =>
//          return user;
//      }
//        This checks two things:
//          1. The user exists in the database (user != null)
//          2. The entered password matches the user’s saved password
//        If both are true → login is successful, and it returns the user.
//
//      return null;
//        If the email doesn’t exist or the password is wrong → it returns null,
//        meaning login failed.

    public User loginUser(String email, String password) {
//        check if a user is present in database or not through email.
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
//👉 Check if the password entered by the user matches the password stored in the database.
        if(user != null && user.getPassword().equals(password))
        {
            return user;
        }
//        invalid email or the password is wrong
        return null;
    }

    //**************************** Step-17 ****************************
//for Step-18 go to application.properties class in resources folder.

//    public List<User> getAllUser() → This method will return a list of all users.
//
//    userRepository.findAll() → This command asks the database (through the userRepository Interface)
//    to fetch all user records that store in the database.

    public List<User> getAllUser() {
        return userRepository.findAll();
    }
}
