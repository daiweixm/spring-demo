package com.example.demo.controller;

import com.example.demo.dto.UserResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/uers")
public class UserController {

     private final Map<Long, UserResponse> dbUser = new ConcurrentHashMap<>();
     private final AtomicLong idGen = new AtomicLong(0);

}
