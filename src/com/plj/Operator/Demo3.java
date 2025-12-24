package com.plj.Operator;

public class Demo3 {
    public static void main(String[] args) {
        // 隐式转换
        // 概念：也叫自动类型提升。就是把一个取值范围小的数据或者变量，赋值给另一个取值范围大的变量。此时不需要我们额外写代码单独实现，是程序自动帮我们完成的。

        byte b = 100;
        short s = 200;
        double d = 20.3;
        double result1 = b + s + d;
        System.out.println(result1);// 320.3

        // 8. 强制转换
        // 概念：强制类型转换，也叫类型转换。就是把一个取值范围大的数据或者变量，强制转换为取值范围小的数据或者变量。
        // 格式：数据类型 变量名 = (数据类型) 被转换的数据或者变量;

        // 示例
        double result2 = 100.5;
        int i = (int) result2;
        System.out.println(i);// 100
    }
}
