package com.example.noembellish;

public class StaticDemo {
    // 静态变量（类级别的变量，所有对象共享）
    public static int count = 0;
    // 非静态变量（每个对象独有）
    private String name;

    // 构造方法：创建对象时count+1
    public StaticDemo(String name) {
        this.name = name;
        count++; // 所有对象共享count
    }

    // 静态方法：只能访问静态变量，不能访问name（非静态）
    public static void showCount() {
        System.out.println("创建了" + count + "个对象");
    }

    // 非静态方法：可以访问静态+非静态成员
    public void showName() {
        System.out.println("名称：" + name + "，总数量：" + count);
    }

}
