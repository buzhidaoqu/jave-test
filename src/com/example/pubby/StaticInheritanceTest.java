package com.example.pubby;

public class StaticInheritanceTest {
    public static void main(String[] args) {
        System.out.println("=== 静态变量继承测试 ===");

        // 1. 通过父类访问和修改静态变量
        Parent.count = 10;
        System.out.println("1. 父类设置 count = 10");
        System.out.println("   Parent.count = " + Parent.count);
        System.out.println("   Child.count = " + Child.count);
        System.out.println();

        // 2. 通过子类访问和修改静态变量
        Child.count = 20;
        System.out.println("2. 子类设置 count = 20");
        System.out.println("   Parent.count = " + Parent.count);
        System.out.println("   Child.count = " + Child.count);
        System.out.println();

    }
}

// 父类
class Parent {
    public static int count = 0;

}

// 子类
class Child extends Parent {
    // 继承了父类的 static count
}