package com.plj.Opp.opptest2;

public class Dog {
    /*
     * 小狗有属性：姓名、年龄。
     * 行为：吃骨头
     * 实现以下需求
     * 要求1：小狗的年龄：0 ~ 15岁
     * 要求2：打印小狗所有的信息：小白，2岁
     * 要求3：调用吃骨头的方法打印效果：2岁的小白，正在吃骨头
     */
    String name;
    private int age;

    public void setAge(int age) {
        if (age >= 0 && age <= 15) {
            this.age = age;
        } else {
            System.out.println("年龄不合法1");
        }
    }

    public int getAge() {
        return this.age;
    }

    public void eatBone() {
        System.out.println(this.age + "岁的" + this.name + "，正在吃骨头");
    }
}
