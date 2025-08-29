package com.aakash.ecommerce.ecommerce_api.controller;

import com.aakash.ecommerce.ecommerce_api.dto.UserResponse;
import com.aakash.ecommerce.ecommerce_api.model.User;
import com.aakash.ecommerce.ecommerce_api.service.JwtService;
import com.aakash.ecommerce.ecommerce_api.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Validated
public class UserController {
    @Autowired
    UserService service;

    @Autowired
    private JwtService jwtService;

    @Autowired
    AuthenticationManager authenticationManager;

    @GetMapping("getUsers")
    public List<UserResponse> getUsers(){
        return service.getUsers();
    }

    @PostMapping("register")
    public UserResponse register(@Valid @RequestBody User user){
        return service.addUser(user);
    }

    @PostMapping("login")
    public String login(@RequestBody User user){

        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

        if(authentication.isAuthenticated())
            return jwtService.generateToken(user.getUsername());
        else
            return "Login Failed";

    }
}
