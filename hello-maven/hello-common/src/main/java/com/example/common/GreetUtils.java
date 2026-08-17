package com.example.common;

import com.google.common.collect.Lists;

/**
 * 公共工具类：多个模块可复用
 */
public class GreetUtils {

    /**
     * 生成问候语，例如 "Hello Maven World"
     */
    public static String greet() {
        var list = Lists.newArrayList("Hello", "Maven", "World");
        return String.join(" ", list);
    }
}
