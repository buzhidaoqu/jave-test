package com.plj.judge;

public class ContinueDemo {
    public static void main(String[] args) {
        // 逢七过
        for (int i = 1; i <= 100; i++) {
            if (i % 7 == 0 || i % 10 == 7 || i / 10 % 10 == 7) {
                continue;
            }
            System.out.println(i);
        }
    }
}
