package com.plj.Method;

public class MethodDemo {
    public static void main(String[] args) {
        /*
         * 6.1 方法重载
         * - 概念：方法重载指同一个类中定义的多个方法之间的关系，满足下列条件的多个方法相互构成重载
         * - 多个方法在同一个类中
         * - 多个方法具有相同的方法名**
         * - 多个方法的参数不相同，类型不同或者数量不同**
         */

    }

    public static void fn(int a) {
        System.out.println(a);
    }

    public static void fn(double a) {
        System.out.println(a);
    }

    public static void fn(int a, int b) {
        System.out.println(a);
    }

    public static void fn(int a, double b) {
        System.out.println(a);
    }

}
