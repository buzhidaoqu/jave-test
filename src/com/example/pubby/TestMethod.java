package com.example.pubby;

public class TestMethod {
    public static void main(String[] args) {
        TestMethod testMethod = new TestMethod();
        // int maxInt = testMethod.max(10, 20);
        // double maxDouble = testMethod.max(10.5, 2.0);
        // System.out.println("maxInt: " + maxInt);
        // System.out.println("maxDouble: " + maxDouble);

        // 调用可变参数的方法
        testMethod.printMax(34, 3, 3, 2, 56.5); // 自动打包成数组
        testMethod.printMax(new double[] { 1, 2, 3 });

    }

    /*
     * 方法重载可以让程序更清晰易读。执行密切相关任务的方法应该使用相同的名字。
     * 
     * 重载的方法必须拥有不同的参数列表。你不能仅仅依据修饰符或者返回类型的不同来重载方法。
     */
    /** 返回两个整数变量较大的值 */
    public int max(int num1, int num2) {
        int result;
        if (num1 > num2)
            result = num1;
        else
            result = num2;

        return result;
    }

    public double max(double num1, double num2) {
        if (num1 > num2)
            return num1;
        else
            return num2;
    }

    /**
     * 可变参数 一个方法中只能指定一个可变参数，它必须是方法的最后一个参数。
     * 可变参数可以接收0个或多个参数。
     * 
     * @param numbers 可变参数 相当于 double[] numbers
     */
    public void printMax(double... numbers) {
        if (numbers.length == 0) {
            System.out.println("No argument passed");
            return;
        }

        double result = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > result) {
                result = numbers[i];
            }
        }
        System.out.println("The max value is " + result);
    }
}
