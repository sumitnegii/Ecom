package com.sumit.Ecom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sumit.Ecom.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {

    


    
}
