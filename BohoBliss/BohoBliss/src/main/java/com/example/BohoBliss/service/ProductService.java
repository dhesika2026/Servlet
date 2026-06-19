package com.example.BohoBliss.service;

import com.example.BohoBliss.model.Product;
import com.example.BohoBliss.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repo;

    //add product service

    public Product addProduct(Product product){
        return repo.save(product);
    }

    //get all product

    public List<Product> getAll(){
        return repo.findAll();
    }

}
