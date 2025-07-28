package com.example.hello.impl;

import com.example.hello.api.HelloService;

/**
 * Simple implementation of the HelloService.
 */
public class HelloServiceImpl implements HelloService {
    
    @Override
    public String greet(String name) {
        return "Hello, " + name + "!";
    }
}
