package com.example.web;

import com.example.common.GreetUtils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * JUnit 5（Jupiter）风格单元测试：验证 hello-common 公共能力
 */
public class AppTest {

    @Test
    void testGreet() {
        String result = GreetUtils.greet();
        assertTrue(result.contains("Hello"));
        assertEquals("Hello Maven World", result);
    }
}
