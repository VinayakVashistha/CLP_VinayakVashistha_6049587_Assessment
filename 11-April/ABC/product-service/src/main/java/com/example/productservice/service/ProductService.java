package com.example.productservice.service;

import com.example.productservice.model.Product;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ProductService {

    private static final Map<Integer, Product> products = new HashMap<>();

    static {
        products.put(101, new Product(101, "Keyboard", 1200.0));
        products.put(102, new Product(102, "Mouse", 500.0));
    }

    public Product getProductById(Integer id) {
        return products.get(id);
    }
}