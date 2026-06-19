package com.example.BohoBliss.controller;

import com.example.BohoBliss.model.Product;
import com.example.BohoBliss.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Products")
public class productController {
    @Autowired
    private ProductService Service;

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product){

        return Service.addProduct(product);
    }

    @GetMapping("/get")
    public List<Product> getAll(){
        return Service.getAll();
    }

}
