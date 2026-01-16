package com.plj.Compute;

import java.util.Random;

public class Test1 {
    public static void main(String[] args) {
        // 给你一个数组 nums 和一个值 val，你需要删除所有数值等于 val 的元素，并返回新的长度。

        // int[] nums = { 0, 1, 2, 2, 3, 0, 4, 2 };
        // int val = 2;
        // int count = removeElement(nums, val);
        // System.out.println(count);

        /*
         * 给你两个整数M和N，M表示红包的总额， N表示红包的个数
         * 现在又N个人来抽红包，每个人都是随机的，打印每个人领的红包金额
         * 限制单次抽取的最大金额的 60%M
         */
        // int m = 20000;
        // int n = 5;
        // printRedPacket(m, n);

        /*
         * 给定两个正序数组 arr1和 arr2，请先合并数组，并找出合并之后数组的中位数。
         */
        int[] arr1 = { 1, 2, 3, 4, 5 };
        int[] arr2 = { 2, 3, 4, 5, 6 };
        findMedianSortedArrays(arr1, arr2);
    }

    public static int removeElement(int[] nums, int val) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[count] = nums[i];
                count++;
            }
        }
        for (int i = 0; i < count; i++) {
            System.out.print(nums[i]);
        }
        System.out.println();
        return count;
    }

    public static void printRedPacket(int m, int n) {
        // 当前抽取的金额
        int money = 0;
        int perhapsRandomMaxMoney = (int) (m * 0.6);
        System.out.println("最新金额为" + perhapsRandomMaxMoney);
        // 随机数获取
        Random random = new Random();
        for (int i = 1; i < n; i++) {
            int perhapsMoney = m - money - (n - i);
            int max = perhapsRandomMaxMoney > perhapsMoney ? perhapsMoney : (int) perhapsRandomMaxMoney;
            int randomMoney = random.nextInt(max);
            money += randomMoney;
            System.out.println("第" + i + "个人领取了" + randomMoney + "元");
        }
        System.out.println("第" + n + "个人领取了" + (m - money) + "元");
    }

    public static void findMedianSortedArrays(int[] arr1, int[] arr2) {
        int maxLength = arr1.length + arr2.length;
        int[] nums = new int[maxLength];
        int arr1Index = 0;
        int arr2Index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (arr1Index == arr1.length) {
                nums[i] = arr2[arr2Index];
                arr2Index++;
                continue;
            }
            if (arr2Index == arr2.length) {
                nums[i] = arr1[arr1Index];
                arr1Index++;
                continue;
            }

            if (arr1[arr1Index] < arr2[arr2Index]) {
                nums[i] = arr1[arr1Index];
                arr1Index++;
            } else {
                nums[i] = arr2[arr2Index];
                arr2Index++;
            }
        }
        // 判断数组是否有序
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i]);
        }
        System.out.println();
        // 查找中位数
        int middle = maxLength / 2;
        if (maxLength % 2 == 0) {
            System.out.println((nums[middle] + nums[middle - 1]) / 2.0);
        } else {
            System.out.println(nums[middle]);
        }
    }
}
