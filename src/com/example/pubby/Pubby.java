package com.example.pubby;

public class Pubby {
    private int age;
    private String name;

    // 构造方法
    public Pubby(String name) {
        this.name = name;
    }

    // 设置 age 的值
    public void setAge(int age) {
        this.age = age;
    }

    // 获取 age 的值
    public int getAge() {
        return age;
    }

    // 获取 name 的值
    public String getName() {
        return name;
    }

    // 主方法
    public static void main(String[] args) {
        // 创建对象
        Pubby pubby = new Pubby("Tommy");
        // 设置 age 的值
        pubby.setAge(10);

        int age = pubby.getAge();
        // 获取 age 的值
        System.out.println("年龄：" + age);
        // 获取 name 的值
        System.out.println("姓名：" + pubby.getName());
    }

}
