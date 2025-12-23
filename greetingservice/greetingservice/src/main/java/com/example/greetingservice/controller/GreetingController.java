package com.example.greetingservice.controller;

import com.example.greetingservice.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class GreetingController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/greet/{id}")
    public String greetUser(@PathVariable Long id) {
        try {
            User user = restTemplate.getForObject(
                    "http://localhost:8080/user/" + id,  // 👈 note the path
                    User.class
            );

            return "Hello " + user.getName() + ", welcome!";

        } catch (Exception e) {
            // Log the error if needed
            System.out.println("Error calling UserService: " + e.getMessage());
            return "Hello Guest, welcome!";
        }
    }
}
