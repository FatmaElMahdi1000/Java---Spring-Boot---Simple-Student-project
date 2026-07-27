package com.example.demo.entity;


import org.springframework.http.HttpStatus;

public class GeneralResponse {

    private HttpStatus statusCode;
    private String message;

    public GeneralResponse(HttpStatus statusCode, String message) {
        this.statusCode = statusCode;
        this.message = message;
    }
}
