package com.example.pubby;

import java.util.Scanner;

public class ScannerTest {
    public static void main(String[] args) {
        ScannerTest scannerTest = new ScannerTest();
        // scannerTest.test1();
        // scannerTest.test2();
        // scannerTest.test3();
        scannerTest.test4();
    }

    // next
    public void test1() {
        Scanner sc = new Scanner(System.in);
        System.out.println("next请输入一个字符串：");
        String str = sc.next();
        System.out.println("next您输入的字符串是：" + str);
        sc.close();
    }

    // nextLine
    public void test2() {
        Scanner sc = new Scanner(System.in);
        System.out.println("nextLine请输入一个字符串：");
        String str = sc.nextLine();
        System.out.println("nextLine您输入的字符串是：" + str);
        sc.close();
    }

    // nextXXX 和 hasNextXXX
    public void test3() {
        System.out.println("请输入数字：");
        Scanner scan = new Scanner(System.in);

        double sum = 0;
        int m = 0;

        while (scan.hasNextDouble()) {
            double x = scan.nextDouble();
            m = m + 1;
            sum = sum + x;
        }

        System.out.println(m + "个数的和为" + sum);
        System.out.println(m + "个数的平均值是" + (sum / m));
        scan.close();
    }

    // 循环输入直到输入q终止
    public void test4() {
        System.out.println("请输入数字：");
        Scanner scan = new Scanner(System.in);
        int c;
        do {
            c = scan.nextInt();
            System.out.println(c);
        } while (c != 0);
        scan.close();
    }
}
