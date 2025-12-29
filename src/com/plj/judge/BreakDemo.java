package com.plj.judge;

import java.util.Scanner;

public class BreakDemo {
    public static void main(String[] args) {
        // break
        // 作用：用于终止switch语句或循环语句的执行
        /*
         * 初始最大生命200，受到X点伤害，技能恢复Y点血，X和Y由键盘录入而来。
         * 假设，游戏人物不会死亡，最少1点血
         * 问：最终游戏人物血量是多少？
         * 要考虑的情况：键盘录入必须大于0，否则需要重新输入
         */
        Scanner sc = new Scanner(System.in);
        int maxLife = 200;
        int x = 0;
        while (true) {
            System.out.println("请输入受到的X点伤害：");
            x = sc.nextInt();
            if (x <= 0) {
                System.out.println("输入错误，请重新输入");
            } else {
                break;
            }
        }
        maxLife = maxLife > x ? maxLife - x : 1;
        System.out.println("当前血量为：" + maxLife);

        int y = 0;

        while (true) {
            System.out.println("请输入技能恢复的Y点血：");
            y = sc.nextInt();
            if (y <= 0) {
                System.out.println("输入错误，请重新输入");
            } else {
                break;
            }
        }
        maxLife = maxLife + y > 200 ? 200 : maxLife + y;
        System.out.println("当前血量为：" + maxLife);
    }
}
