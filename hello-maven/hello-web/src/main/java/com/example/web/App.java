package com.example.web;

import com.example.common.GreetUtils;

public class App {
    public static void main(String[] args) {
        // 复用 hello-common 公共模块的问候语
        System.out.println(GreetUtils.greet());
        // CI 测试触发：自动化构建应检测到此改动并重新运行
    }
}
