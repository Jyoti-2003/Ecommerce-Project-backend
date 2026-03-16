package com.jyoti.Ecommerce_Project.Repository;

import com.jyoti.Ecommerce_Project.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


//**************************** Step-11 ****************************
//for Step-12 go to UserRepository class in Repository folder.
@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

}
