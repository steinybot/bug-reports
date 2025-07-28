package com.example.hello.api;

/**
 * Simple hello world service interface.
 */
public interface HelloService {
    
    /**
     * Get a greeting message.
     * @param name the name to greet
     * @return a greeting message
     */
    String greet(String name);
}
