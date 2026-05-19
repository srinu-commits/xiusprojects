package com.xius.ericsson.bs.singletonClasses;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.SAXException;

public class SAXParserSingleton {

    // Step 1: Declare the singleton instance
    private static SAXParser singletonParser;

    // Step 2: Create a private constructor to prevent instantiation
    private SAXParserSingleton() {
    }

// Step 3: Create a public static method to provide access to the instance
  
 // ThreadLocal ensures each thread gets its own SAXParser instance
    private static final ThreadLocal<SAXParser> threadLocalParser = ThreadLocal.withInitial(() -> {
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            return factory.newSAXParser();
        } catch (ParserConfigurationException | SAXException e) {
            throw new RuntimeException("Error creating SAXParser", e);
        }
    });

    // Public method to retrieve the SAXParser for the current thread
    public static SAXParser getSAXParser() {
        return threadLocalParser.get();
    }
    
    
    
    // Step 4: Optionally, you can also provide a way to reset the singleton
    public static void resetSingleton() {
        singletonParser = null; // Reset the singleton instance
    }
}
