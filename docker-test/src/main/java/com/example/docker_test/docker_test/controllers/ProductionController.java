//package com.example.docker_test.docker_test.controllers;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Profile;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@Profile("production")
//@RestController
//public class ProductionController {
//    @Value("${app.message}")
//    private String message;
//
//    @GetMapping("/hello")
//    public String printHello() {
//        return "I'm production" + this.message;
//    }
//}
