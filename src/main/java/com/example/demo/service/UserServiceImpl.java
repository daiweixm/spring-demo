package com.example.demo.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope
public class UserServiceImpl implements UserService{

    public UserServiceImpl(){
        System.out.println(">>> UserServiceImpl 被实例化。");
    }

    @Override
    public String greet(String name) {
        return "greet to "+name;
    }
}
