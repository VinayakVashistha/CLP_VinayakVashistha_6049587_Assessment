package com.example.userservice.service;

import com.example.userservice.model.User;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    private static final Map<Integer, User> users = new HashMap<>();

    static {
        users.put(1, new User(1, "Amit", "amit@test.com"));
        users.put(2, new User(2, "Rahul", "rahul@test.com"));
    }

    public User getUserById(Integer id) {
        return users.get(id);
    }
}