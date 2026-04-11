package com.example.orderservice.service;

import com.example.orderservice.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    @Autowired
    private RestTemplate restTemplate;

    public OrderResponse createOrder(Integer userId, Integer productId, Integer quantity) {

        User user = restTemplate.getForObject(
                "http://user-service/users/" + userId, User.class);

        Product product = restTemplate.getForObject(
                "http://product-service/products/" + productId, Product.class);

        if (user == null) throw new RuntimeException("User not found");
        if (product == null) throw new RuntimeException("Product not found");

        OrderResponse response = new OrderResponse();
        response.setOrderId(5001);
        response.setUserName(user.getName());
        response.setProductName(product.getName());
        response.setQuantity(quantity);
        response.setTotalPrice(product.getPrice() * quantity);

        return response;
    }
}