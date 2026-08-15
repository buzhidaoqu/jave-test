package com.example;

import com.google.common.collect.Lists;

public class App {
    public static void main(String[] args) {
        var list = Lists.newArrayList("Hello", "Maven", "World");
        System.out.println(String.join(" ", list));
    }

    // 可被单元测试调用的方法
    public String greet() {
        var list = Lists.newArrayList("Hello", "Maven", "World");
        return String.join(" ", list);
    }
}