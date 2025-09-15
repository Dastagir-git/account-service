package com.order.orderService.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {


    @GetMapping("/")
    public String delete(){
        return "<h1>Deleted</h1>";
    }

    @GetMapping("/detaildeletes")
    public String getDetails(){
        return "<h1>Details Fetched</h1>";
    }

}
