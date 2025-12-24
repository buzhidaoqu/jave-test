package com.plj.Operator;

import java.util.Scanner;

public class OperatorDemo7 {
    public static void main(String[] args) {
        // 14. 扩展赋值运算符
        // 注意：扩展的赋值运算符中隐层还包含了一个强制转换。以+=为例。a += b ;实际上相当于 a = (byte)(a + b);
        int a = 10;
        int b = 200;
        a += b;
        System.out.println(a);

        // 15. 关系运算符
        // 系运算符最终的结果一定是布尔类型的。要么是true，要么是false

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入我的身高：");
        double height = sc.nextInt();
        System.out.println("请输入你的身高：");
        double height2 = sc.nextInt();
        boolean result = height > height2;
        System.out.println(result);
    }
}
