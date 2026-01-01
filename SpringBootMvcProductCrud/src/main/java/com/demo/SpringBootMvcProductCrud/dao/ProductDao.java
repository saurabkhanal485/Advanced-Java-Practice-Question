package com.demo.SpringBootMvcProductCrud.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.SpringBootMvcProductCrud.beans.Product;

@Repository
public interface ProductDao  extends JpaRepository<Product,Integer>{

}
