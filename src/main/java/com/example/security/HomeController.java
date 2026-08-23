package com.example.security;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RestController
public class HomeController {
    @GetMapping("")
    String hello(){
        return "hello";
    }
    @PostMapping("")
    String valid(){
        return "valid";
    }
    @GetMapping("/csrf")
    Object csrf(HttpServletRequest request){
        return request.getAttribute("_csrf");
    }
}
