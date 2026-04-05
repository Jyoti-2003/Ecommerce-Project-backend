package com.jyoti.Ecommerce_Project.Repository;

import com.jyoti.Ecommerce_Project.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

//**************************** Step-12 ****************************
//for Step-13 go to UserController class in Controller folder.
@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    //**************************** Step-15 ****************************
//for Step-16 go to UserController class in Controller  folder line-78.
//    User findByEmail(String email);

    Optional<User> findByEmail(String email);  // ← add this line
}
