package com.plj.judge;

import java.util.Random;
import java.util.Scanner;

public class WhileDemo {
    public static void main(String[] args) {
        // 假设你在银行投资了100000元，银行给出的复利是1.7%，问多少年后能实现本金翻倍？
        double money = 100000;
        double totalMoney = 200000;
        double rate = 0.017;
        int year = 0;

        while (money < totalMoney) {
            money += money * rate;
            year++;
        }
        System.out.println("需要" + year + "年");

        // 写个猜数字游戏，给一个1-100随机整数，然后用户输入数值，比较回复大了、小了，直到用户猜出来为止
        // int number = (int) (Math.random() * 100 + 1);
        Random random = new Random();
        int number = random.nextInt(1, 101);

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("请输入数字：");
            int input = scanner.nextInt();
            if (input > number) {
                System.out.println("大了");
            } else if (input < number) {
                System.out.println("小了");
            } else {
                System.out.println("猜对了");
                break;
            }
        }
    }
}
