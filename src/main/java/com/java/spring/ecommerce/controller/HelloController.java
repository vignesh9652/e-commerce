package com.java.spring.ecommerce.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/hello")
public class HelloController {

   //GET , POST , PUT , DELETE

    //Request Handler Method
    //http://localhost:8080/api/v1/hello/get
    @GetMapping
    public String getHello(){
        return "Get Request From HelloController";
    }

    @PostMapping
    public String postHello(){
        return "Post Request From HelloController";
    }

    @PutMapping
    public String putHello(){
        return "Put Request From HelloController";
    }

    @DeleteMapping
    public String deleteHello(){
        return "Delete Request From HelloController";
    }
}
