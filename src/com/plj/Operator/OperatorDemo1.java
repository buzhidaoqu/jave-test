package com.plj.Operator;

public class OperatorDemo1 {
    public static void main(String[] args) {
        // + - * / %
        // 1. 整数计算
        int a = 10;
        int b = 3;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        System.out.println("----------------");
        // 2. 浮点数计算
        // 小数直接参与计算，结果有可能不精确的
        double c = 1.1;
        double d = 1.01;
        System.out.println(c + d);
        System.out.println(c - d);
        System.out.println(c * d);
        System.out.println(c / d);
        System.out.println(c % d);
    }
}
