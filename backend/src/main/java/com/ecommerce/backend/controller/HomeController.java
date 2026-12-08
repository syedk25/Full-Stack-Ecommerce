package com.ecommerce.backend.controller;

import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.backend.response.ApiResponse;

import org.springframework.web.bind.annotation.GetMapping; 


@RestController 
public class HomeController {
 @GetMapping("/")
 public ApiResponse HomeControllerHandler( ) {
    ApiResponse response = new ApiResponse();
    response.setMessage("Welcome to the E-commerce Backend API!");
    return response;
 }


 
}
