package com.example.high;

import java.util.List;

public class GenericMethodTest {
    public static void main(String[] args) {
        GenericMethodTest gener = new GenericMethodTest();
        // gener.test1();
        // gener.test2();
        gener.test3();
    }

    // 泛型方法 printArray
    public static <E> void printArray(E[] inputArray) {
        for (E element : inputArray) {
            System.out.printf("%s ", element);
        }
        System.out.println();
    }

    // 泛型方法 maximum
    // 继承 Comparable 接口的类
    public static <T extends Comparable<T>> T maximum(T x, T y, T z) {
        T max = x; // 假设x是初始最大值
        if (y.compareTo(max) > 0) {
            max = y; // y 更大
        }
        if (z.compareTo(max) > 0) {
            max = z; // 现在 z 更大
        }
        return max; // 返回最大对象
    }

    // 泛型方法 getData
    // 用于获取 List 中的第一个元素
    public static void getData(List<?> data) {
        System.out.println("data :" + data.get(0));
    }

    public void test1() {
        // 创建不同类型数组： Integer, Double 和 Character
        Integer[] intArray = { 1, 2, 3, 4, 5 };
        Double[] doubleArray = { 1.1, 2.2, 3.3, 4.4 };
        Character[] charArray = { 'H', 'E', 'L', 'L', 'O' };

        System.out.println("整型数组元素为:");
        printArray(intArray); // 传递一个整型数组

        System.out.println("\n双精度型数组元素为:");
        printArray(doubleArray); // 传递一个双精度型数组

        System.out.println("\n字符型数组元素为:");
        printArray(charArray); // 传递一个字符型数组
    }

    public void test2() {
        System.out.println("最大值为: " + maximum(4, 2, 3));
        System.out.println("最大值为: " + maximum(1.1, 2.2, 3.3));
        System.out.println("最大值为: " + maximum('H', 'E', 'L'));
    }

    public void test3() {
        getData(List.of(1, 2, 3));
        getData(List.of("a", "b", "c"));
    }
}
