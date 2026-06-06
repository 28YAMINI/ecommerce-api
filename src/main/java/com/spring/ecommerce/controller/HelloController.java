package com.spring.ecommerce.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/hello")
public class HelloController {
    @GetMapping
    public String getHello(){
        return "Get Request from Hello";
    }
    @PostMapping
    public String postHello(){
        return "Post Request from Hello";
    }
    @PutMapping
    public String putHello() {
        return "Put Request from Hello";
    }
    @DeleteMapping
    public String deleteHello(){
        return "Delete Request from Hello";
    }

}
