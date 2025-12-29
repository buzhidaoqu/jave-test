package com.plj.Array;

import java.util.Scanner;

public class ArrayDemo {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30 };
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        /*
         * 已知数组元素为 {33,5,22,44,55,33}
         * 键盘录入任意一个数据，查找这个数据在数组中是否存在
         * 如果数组中要查找的数据出现多次，只要显示第一次的索引即可
         */;

        int[] arr1 = { 33, 5, 22, 44, 55, 33 };
        System.out.println("请输入一个数字：");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        boolean flag = false;
        for (int i = 0; i < arr1.length; i++) {
            if (num == arr1[i]) {
                flag = true;
                System.out.println("找到了，索引是：" + i);
                break;
            }
        }
        if (!flag) {
            System.out.println("没找到");
        }
    }

}
