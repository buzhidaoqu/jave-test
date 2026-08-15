package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * JUnit 5（Jupiter）风格单元测试
 */
public class AppTest {

    @Test
    void testGreet() {
        App app = new App();
        String result = app.greet();
        assertTrue(result.contains("Hello"));
        assertEquals("Hello Maven World", result);
    }
}
