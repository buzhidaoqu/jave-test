package com.plj.judge;

import java.util.Scanner;

public class SwitchDemo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        /**
         * 键盘录入星期数，显示今天的减肥活动。
         * - 周一：跑步
         * - 周二：游泳
         * - 周三：慢走
         * - 周四：动感单车
         * - 周五：拳击
         * - 周六：爬山
         * - 周日：好好吃一顿
         */
        System.out.println("请输入星期：");
        int week = scanner.nextInt();
        switch (week) {
            case 1:
                System.out.println("跑步");
                break;
            case 2:
                System.out.println("游泳");
                break;
            case 3:
                System.out.println("慢走");
                break;
            case 4:
                System.out.println("动感单车");
                break;
            case 5:
                System.out.println("拳击");
                break;
            case 6:
                System.out.println("爬山");
                break;
            case 7:
                System.out.println("好好吃一顿");
                break;
            default:
                System.out.println("输入错误");
        }

        /*
         * - default的位置和省略情况
         * default可以放在任意位置，也可以省略
         * - case穿透
         * 不写break会引发case穿透现象
         */
        // case穿透定义
        // 如果多个case后面的数值是连续的，那么我们可以只写其中一个，剩下的可以省略不写，直到遇到break关键字为止。

        // 1. 请用代码实现：根据用户指定的月份，打印该月份所属的季节。
        // 3,4,5 春季
        // 6,7,8 夏季
        // 9,10,11 秋季
        // 12,1,2 冬季
        System.out.println("请输入月份：");
        int month = scanner.nextInt();
        switch (month) {
            case 12:
            case 1:
            case 2:
                System.out.println("冬季");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("春季");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("夏季");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("秋季");
                break;
            default:
                System.out.println("输入错误");
        }

        // - yield关键字
        // yield关键字的作用：可以用来在switch语句中定义并返回值。
        // 利用switch模拟计算器 + - * /
        System.out.println("请输入第一个数：");
        int num1 = scanner.nextInt();
        System.out.println("请输入运算符：");
        String operator = scanner.next();
        System.out.println("请输入第二个数：");
        int num2 = scanner.nextInt();

        int result = switch (operator) {
            case "+" -> {
                yield num1 + num2;
            }
            case "-" -> {
                yield num1 - num2;
            }
            case "*" -> {
                yield num1 * num2;
            }
            case "/" -> {
                yield num1 / num2;
            }
            default -> {
                System.out.println("输入错误");
                yield 0;
            }
        };
        System.out.println(result);

//        写个猜数字游戏，给一个随机整数，然后用户输入数值，比较回复大了、小了，直到用户猜出来为止
        int number = (int)(Math.random() * 100 + 1);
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
