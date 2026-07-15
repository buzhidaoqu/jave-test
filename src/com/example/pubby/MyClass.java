package com.example.pubby;

public abstract class MyClass { // 默认访问修饰符
    int x = 10; // 默认访问修饰符
    private String format = "MyClass";
    protected String format2 = "MyClass";

    public String getFormat() {
        return format;
    }

    protected String getFormat2() {
        return format2;
    }

    void display() { // 默认访问修饰符
        System.out.println("Value of x is: " + x);
    }

    abstract void abstractMethod();

}
