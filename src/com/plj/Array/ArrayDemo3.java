package com.plj.Array;

import java.util.Arrays;
import java.util.List;

public class ArrayDemo3 {
    public static void main(String[] args) {
        // Arrays 类提供了一些静态方法，用于操作数组
        int[] arr = { 5, 1, 3, 2 };
        // 1. 打印数组（直接看内容，不用遍历）
        System.out.println(Arrays.toString(arr));
        // 2. 数组排序（升序）
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        // 3. 数组填充（批量赋值）
        // Arrays.fill(arr, 100);
        // System.out.println(Arrays.toString(arr));
        // 4. 数组复制
        int[] arr2 = Arrays.copyOf(arr, arr.length);
        System.out.println(Arrays.toString(arr2));
        // 5.查找元素（二分查找，前提：数组已排序）
        int index = Arrays.binarySearch(arr, 3);
        System.out.println(index);
        // 6.数组比较（判断内容是否相同）
        int arr3[] = { 5, 1, 3, 3 };
        boolean isSame = Arrays.equals(arr, arr3); // false
        System.out.println(isSame);
        // 7. 二维数组打印
        int[][] arr4 = { { 1, 2, 3 }, { 4, 5, 6 } };
        System.out.println(Arrays.deepToString(arr4));
        // 8.数组转集合（常用）
        Integer[] arr5 = { 1, 2, 3 };
        List<Integer> list = Arrays.asList(arr5);
        System.out.println(list);
    }
}
