package com.example.database_basic_auth_34._2.controller;

import com.example.database_basic_auth_34._2.entity.MyUser;
import com.example.database_basic_auth_34._2.service.MyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class MyController {

    @Autowired
    MyService service;

    @Autowired
    PasswordEncoder encoder;

    @PostMapping("/api/register")
    public ResponseEntity<?> registerUser(@RequestBody MyUser user)
    {
        System.out.println("***************");
        user.setPassword(encoder.encode((CharSequence) user.getPassword()));
        return new ResponseEntity<>(service.registerUser(user), HttpStatus.CREATED);
    }

    @GetMapping("/basicauth")
    public ResponseEntity<?> checkauth()
    {
        return ResponseEntity.ok("subham");
    }

}
