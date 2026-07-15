package com.example.Minus;

class Vehicle {
}

public class selfAddMinus extends Vehicle {
    public static void main(String[] args) {
        // test2();
        // Vehicle a = new selfAddMinus();
        // System.out.println(a instanceof selfAddMinus);// true
        test4();
    }

    public static void test() {
        /*
         * 2、前缀自增自减法(++a,--a): 先进行自增或者自减运算，再进行表达式运算。
         * 
         * 3、后缀自增自减法(a++,a--): 先进行表达式运算，再进行自增或者自减运算 实例
         */
        int a = 5;
        int b = 5;
        int c = a++;
        int d = ++b;
        System.out.println(c);
        System.out.println(d);
    }

    public static void test2() {
        // 当使用与逻辑运算符时，在两个操作数都为true时，结果才为true，但是当得到第一个操作为false时，其结果就必定是false，这时候就不会再判断第二个操作了。
        int a = 5;// 定义一个变量；
        boolean b = (a < 4) && (a++ < 10);
        System.out.println("使用短路逻辑运算符的结果为" + b);
        System.out.println("a的结果为" + a);// 5
    }

    // instanceof 运算符
    public static void test3() {
        // instanceof 运算符用于判断一个对象是否是某个类的实例。
        // 语法：对象 instanceof 类名
        // 返回值：boolean
        // 说明：如果对象是类的实例，返回true，否则返回false。
        Object a = new Object();
        boolean b = a instanceof Object;
        System.out.println("a是否是Object类的实例为" + b);// true
    }

    // break 语句用于跳出循环
    public static void test4() {
        int[] nums = { 10, 20, 30 };
        for (int i : nums) {
            if (i == 20) {
                break;
            }
            System.out.println(i);
        }
    }
}
