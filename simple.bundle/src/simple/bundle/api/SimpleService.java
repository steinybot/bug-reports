package simple.bundle.api;

/**
 * A simple utility class for demonstration.
 */
public class SimpleUtils {
    
    /**
     * Returns a greeting message.
     * 
     * @param name the name to greet
     * @return a greeting message
     */
    public static String greet(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, World!";
        }
        return "Hello, " + name + "!";
    }
    
    /**
     * Capitalizes the first letter of each word in a string.
     * 
     * @param text the text to capitalize
     * @return the capitalized text
     */
    public static String capitalize(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        
        StringBuilder result = new StringBuilder();
        boolean capitalizeNext = true;
        
        for (char c : text.toCharArray()) {
            if (Character.isWhitespace(c)) {
                capitalizeNext = true;
                result.append(c);
            } else if (capitalizeNext) {
                result.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
        
        return result.toString();
    }
}
