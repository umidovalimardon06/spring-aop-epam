package com.epam.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    public String getUser(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive!");
        }
        return "User_" + id;
    }

    public void saveUser(String name) {
        System.out.println("Saving user: " + name);
    }
}