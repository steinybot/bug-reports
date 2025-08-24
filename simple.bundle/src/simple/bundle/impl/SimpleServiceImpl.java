package simple.bundle.impl;

import simple.bundle.api.SimpleService;

/**
 * Simple implementation of the SimpleService interface.
 */
public class SimpleServiceImpl implements SimpleService {

    @Override
    public String greet(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, World!";
        }
        return "Hello, " + name + "!";
    }
}
