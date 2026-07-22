package com.example.classdemo;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionDemo {
    public static void main(String[] args) throws Exception {
        // 获取 Class 对象
        Class<?> clazz = Person.class;

        // 创造对象
        Constructor<?> constructor = clazz.getDeclaredConstructor(String.class, int.class);

        Object person = constructor.newInstance("John", 30);

        // 访问字段
        Field nameField = clazz.getDeclaredField("name");
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void greet(String message) {
        System.out.println(name + " says: " + message);
    }
}
