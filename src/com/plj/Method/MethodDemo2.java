package com.plj.Method;

import java.util.Scanner;

public class MethodDemo2 {
    public static void main(String[] args) {
        /*
         * 练习1：评委打分
         * 需求：
         * 跳水比赛有五个评委打分，分数在0~100之间。最终得分会去掉一个最高分，去掉一个最低分，剩余的分数再求平均数，改平均数为选手最终得分。
         * 要求1：利用键盘录入5个整数存入数组当中，如果分数超出范围需要重新录入
         * 要求2：定义方法分别求数组的最大值和最小值
         * 要求3：计算五名评委的总分
         * 要求4：总分 – 最大值 – 最小值，求选手最终平均分
         */
        Scanner scanner = new Scanner(System.in);
        // 调用方法时传入scanner
        int[] scores = getScore(5, scanner);
        // 程序结束前关闭资源
        scanner.close();
        int max = getMax(scores);
        int min = getMin(scores);
        int total = getTotal(scores);
        int avg = (total - max - min) / (scores.length - 2);
        System.out.println("选手最终得分为：" + avg);
    }

    /**
     * 录入指定数量的分数
     * 
     * @param score   需要录入的分数数量
     * @param scanner Scanner对象（从外部传入，避免资源泄漏）
     * @return 分数数组
     */
    public static int[] getScore(int score, Scanner scanner) {
        int[] list = new int[score];
        int index = 0;
        while (true) {
            System.out.println("请输入第" + (index + 1) + "个分数");
            int num = scanner.nextInt();
            if (num >= 0 && num <= 100) {
                list[index] = num;
                index++;
            } else {
                System.out.println("输入有误，请重新输入");
            }
            if (index == score) {
                break;
            }

        }
        return list;
    }

    // 获取数组最大值
    public static int getMax(int[] list) {
        int max = list[0];
        for (int i = 1; i < list.length; i++) {
            if (list[i] > max) {
                max = list[i];
            }
        }
        return max;
    }

    // 获取数组最小值
    public static int getMin(int[] list) {
        int min = list[0];
        for (int i = 1; i < list.length; i++) {
            if (list[i] < min) {
                min = list[i];
            }
        }
        return min;
    }

    // 获取数组内数值总和
    public static int getTotal(int[] list) {
        int total = 0;
        for (int i = 0; i < list.length; i++) {
            total += list[i];
        }
        return total;
    }
}
