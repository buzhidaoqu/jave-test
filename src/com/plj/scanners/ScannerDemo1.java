package com.plj.scanners;

import java.util.Scanner;

public class ScannerDemo1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        // System.out.println("请输入一个整数：");
        // int num = scanner.nextInt();
        // System.out.println("你输入的整数是：" + num);

        // System.out.println("请输入一个浮点数：");
        // double num2 = scanner.nextDouble();
        // System.out.println("你输入的浮点数是：" + num2);

        // System.out.println("请输入一个字符串：");
        // String str = scanner.next();
        // System.out.println("你输入的字符串是：" + str);

        // BMI = 体重 / 身高的平方
        System.out.println("请输入你的体重（kg）：");
        double weight = scanner.nextDouble();
        System.out.println("请输入你的身高（m）：");
        double height = scanner.nextDouble();

        System.out.println("体重：" + weight + "kg");
        System.out.println("身高：" + height + "m");
        double bmi = weight / (height * height);
        System.out.println("你的BMI指数是：" + bmi);

    }
}
