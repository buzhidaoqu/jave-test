package com.example.classdemo;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionDemo {
    public static void main(String[] args) throws Exception {
        // 创建Class对象
        Class<?> clazz = Person.class;
        // 创造对象
        Constructor<?> constructor = clazz.getDeclaredConstructor(String.class, int.class);
        Object person = constructor.newInstance("John", 30);

        // 访问字段
        Field nameField = clazz.getDeclaredField("name");
        nameField.setAccessible(true);
        String name = (String) nameField.get(person);
        System.out.println("Name: " + name);

        // 修改字段
        nameField.set(person, "Jane");
        System.out.println("Updated Name: " + nameField.get(person));

        // 调用方法
        Method greetMethod = clazz.getDeclaredMethod("greet", String.class);
        greetMethod.invoke(person, "Hello, Reflection!");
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

    public void getName() {
        System.out.println(name);
    }
}
