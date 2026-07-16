package com.example.pubby;

import java.util.Arrays;

public class TestArray {
    public static void main(String[] args) {
        TestArray testArray = new TestArray();
        // testArray.test1();

        // int[] result = testArray.reverse(new int[] { 1, 2, 3, 4, 5 });
        // System.out.println(Arrays.toString(result));

        // testArray.test2();

        testArray.test3();
    }

    public void test1() {
        // 数组大小
        int size = 10;
        // 定义数组
        double[] myList = new double[size];
        myList[0] = 5.6;
        myList[1] = 4.5;
        myList[2] = 3.3;
        myList[3] = 13.2;
        myList[4] = 4.0;
        myList[5] = 34.33;
        myList[6] = 34.0;
        myList[7] = 45.45;
        myList[8] = 99.993;
        myList[9] = 11123;
        // 计算所有元素的总和
        double total = 0;
        for (double aMyList : myList) {
            total += aMyList;
        }
        System.out.println("总和为： " + total);
    }

    public int[] reverse(int[] list) {
        int[] result = new int[list.length];

        for (int i = 0, j = result.length - 1; i < list.length; i++, j--) {
            result[j] = list[i];
        }
        return result;
    }

    // 二维数组
    public void test2() {
        String[][] s = new String[2][];
        s[0] = new String[2];
        s[1] = new String[3];
        s[0][0] = new String("Good");
        s[0][1] = new String("Luck");
        s[1][0] = new String("to");
        s[1][1] = new String("you");
        s[1][2] = new String("!");
        System.out.println(s[0][0]);
    }

    // 方法
    public void test3() {
        int[] myList = new int[10];
        // 给数组赋值：通过 fill 方法
        Arrays.fill(myList, 100);
        System.out.println(Arrays.toString(myList));

        // 对数组排序：通过 sort 方法,按升序。
        int[] myList2 = { 5, 3, 2, 4, 1 };
        Arrays.sort(myList2);
        System.out.println(Arrays.toString(myList2));

        // 比较数组：通过 equals 方法比较数组中元素值是否相等。如果两个数组以相同顺序包含相同的元素，则两个数组是相等的
        System.out.println(Arrays.equals(myList, myList2));

        // 查找数组元素：通过 binarySearch 方法能对排序好的数组进行二分查找法操作。
        System.out.println(Arrays.binarySearch(myList2, 3));
    }
}
