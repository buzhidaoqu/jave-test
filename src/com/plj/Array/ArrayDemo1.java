package com.plj.Array;

public class ArrayDemo1 {
    public static void main(String[] args) {

    }

    public static void targetArr() {
        /*
         * 给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target 的那两个 整数，并输出它们的数组索引。
         * 提示：先不用考虑效率问题，两层循环即可完成
         * 要求1：只要输出第一对满足要求的情况
         * 要求2：输出所有满足要求的情况
         * 数组nums = [2, 7, 3, 5, 6] target = 9
         */

        int[] arr = { 2, 7, 3, 5, 6, 6, 8 };
        int target = 9;
        for (int arrIndex = 0; arrIndex < arr.length; arrIndex++) {
            int item1 = arr[arrIndex];
            for (int index = arrIndex + 1; index < arr.length; index++) {
                int item2 = arr[index];
                if (item1 + item2 == target) {
                    System.out.println("整数为" + item1 + " " + item2);
                    System.out.println("索引为" + arrIndex + " " + index);
                    break;
                }
            }
        }
    }

    public static int[] addSum() {
        /*
         * 练习2：合并有序数组
         * 需求：
         * 给你两个有序数组 arr1 和 arr2
         * 将两个数组中的数据合并到一个大数组中。
         * 要求：合并之后的大数组也是有序的
         * arr1：1 3 5 7 9 13
         * arr2：2 4 6 8 10 11 15 19
         * arr3：1 2 3 4 5 6 7 8 9 10
         */

        int[] arr1 = { 1, 3, 5, 7, 9, 12 };
        int[] arr2 = { 2, 4, 6, 8, 10, 11, 13, 14 };
        int[] arr3 = new int[arr1.length + arr2.length];
        int arr1Index = 0;
        int arr2Index = 0;
        int arr3Index = 0;
        while (true) {
            if (arr1Index < arr1.length && arr1[arr1Index] <= arr2[arr2Index]) {
                arr3[arr3Index] = arr1[arr1Index];
                arr1Index++;
            } else if (arr2Index < arr2.length) {
                arr3[arr3Index] = arr2[arr2Index];
                arr2Index++;
            }
            if (arr3Index == arr3.length - 1) {
                break;
            }
            arr3Index++;
        }
        return arr3;
    }

    public static void printArr(int[] arr) {
        for (int arr2 = 0; arr2 < arr.length; arr2++) {
            System.out.println(arr[arr2]);
        }
    }
}
