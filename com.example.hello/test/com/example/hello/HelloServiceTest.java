package com.example.hello;

import com.example.hello.api.HelloService;
import com.example.hello.impl.HelloServiceImpl;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Simple tests for the HelloService implementation.
 */
public class HelloServiceTest {
    
    @Test
    public void testGreeting() {
        HelloService service = new HelloServiceImpl();
        String result = service.greet("World");
        
        assertNotNull(result, "Result should not be null");
        assertEquals("Hello, World!", result);
    }
    
    @Test
    public void testGreetingWithDifferentName() {
        HelloService service = new HelloServiceImpl();
        String result = service.greet("bnd");
        
        assertNotNull(result, "Result should not be null");
        assertEquals("Hello, bnd!", result);
    }
}
