package com.example.pubby;

public class RunoobTest {
    // 成员/实例变量
    public String name;
    // 静态变量
    public static int count;

    private String sex;

    // 构造方法：创建对象时count+1
    public RunoobTest(String str) {
        // 局部变量
        String localName = str; // 参数变量
        this.name = localName;
        count++; // 所有对象共享count

    }

    public static void main(String[] args) {

        RunoobTest r1 = new RunoobTest("小明");
        RunoobTest r2 = new RunoobTest("小红");
        System.out.println(count); // 输出：2
        System.out.println(r1.name); // 输出：小明
        System.out.println(r2.name); // 输出：小红
        r1.sex = "男";
        r2.sex = "女";
        System.out.println(r1.sex); // 输出：男
        System.out.println(r2.sex); // 输出：女
    }
}
