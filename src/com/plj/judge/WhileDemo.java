package com.plj.judge;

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
    }
}
