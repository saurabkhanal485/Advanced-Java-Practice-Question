package com.demo.SpringBootMvcProductCrud.service;

import java.util.List;

import com.demo.SpringBootMvcProductCrud.beans.Product;

public interface ProductService {

	List<Product> findAllProducts();

	void addnewProduct(Product product);

	Product getById(int pid);

	void updateProduct(Product prod);

	void deleteproduct(int pid);

}
