package com.cvr.carapp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequestMapping("car")
@RestController 
class CarController{
public CarController(){
    System.out.println("CarController created");
}
@GetMapping
public String getCar(){
    return "this is a car";
}
}