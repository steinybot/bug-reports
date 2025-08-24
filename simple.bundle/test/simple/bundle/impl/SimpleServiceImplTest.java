package simple.bundle.api;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for SimpleUtils.
 */
public class SimpleUtilsTest {

    @Test
    public void testGreetWithName() {
        String result = SimpleUtils.greet("World");
        assertEquals("Hello, World!", result);
    }

    @Test
    public void testGreetWithNull() {
        String result = SimpleUtils.greet(null);
        assertEquals("Hello, World!", result);
    }

    @Test
    public void testGreetWithEmpty() {
        String result = SimpleUtils.greet("");
        assertEquals("Hello, World!", result);
    }
    
    @Test
    public void testCapitalizeNormal() {
        String result = SimpleUtils.capitalize("hello world");
        assertEquals("Hello World", result);
    }
    
    @Test
    public void testCapitalizeNull() {
        String result = SimpleUtils.capitalize(null);
        assertNull(result);
    }
    
    @Test
    public void testCapitalizeEmpty() {
        String result = SimpleUtils.capitalize("");
        assertEquals("", result);
    }
    
    @Test
    public void testCapitalizeMixed() {
        String result = SimpleUtils.capitalize("hELLo WoRLD");
        assertEquals("Hello World", result);
    }
}
