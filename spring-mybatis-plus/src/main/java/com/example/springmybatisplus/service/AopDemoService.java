package com.example.springmybatisplus.service;

import org.springframework.stereotype.Service;

/**
 * AOP 演示用的普通业务类。
 * 注意：它没有任何 AOP 相关代码，纯粹写业务。
 * 但因为它在 service 包下，LogAspect 的切点会命中它，
 * 方法被调用时日志会自动打印 —— 这就是 AOP "无侵入" 的体现。
 */
@Service
public class AopDemoService {

    public void doWork(String task) {
        System.out.println("  → AopDemoService.doWork 真正干活: " + task);
    }

    public int add(int a, int b) {
        return a + b;
    }
}
