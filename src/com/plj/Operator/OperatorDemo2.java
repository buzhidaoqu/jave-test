package com.plj.Operator;

import java.util.Scanner;

public class OperatorDemo2 {
    public static void main(String[] args) {

        // 键盘录入一个三位数，将其拆分为个位、十位、百位后，打印在控制台

        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个三位数：");
        int num = scanner.nextInt();

        int hundred = num / 100;
        int ten = num / 10 % 10;
        int unit = num % 10;

        System.out.println("百位：" + hundred);
        System.out.println("十位：" + ten);
        System.out.println("个位：" + unit);
    }
}
