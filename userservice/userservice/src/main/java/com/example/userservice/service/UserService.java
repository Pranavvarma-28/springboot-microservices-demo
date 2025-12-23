package com.example.userservice.service;

import org.springframework.stereotype.Service;
import com.example.userservice.model.User;

@Service
public class UserService {

    public String registerUser(User user) {
        return "User " + user.getName() + " registered successfully";
    }
}
