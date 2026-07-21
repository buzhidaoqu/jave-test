package com.example.pubby;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ExceptionTest {
    public static void main(String[] args) {
        try {
            ExceptionTest exceptionTest = new ExceptionTest();
            // exceptionTest.readFile("src/static/files/readDemo.txt");
            exceptionTest.test5();

        } catch (Exception e) {
            System.out.println("异常信息：" + e.toString());
            e.printStackTrace();
        }
        // 自定义异常使用

        CheckingAccount c = new CheckingAccount(101);
        System.out.println("Depositing $500...");
        c.deposit(500.00);
        try {
            System.out.println("\nWithdrawing $100...");
            c.withdraw(100.00);
            System.out.println("\nWithdrawing $600...");
            c.withdraw(600.00);
        } catch (InsufficientFundsException e) {
            System.out.println("Sorry, but you are short $"
                    + e.getAmount());
            e.printStackTrace();
        }
    }

    public void test1() {
        // System.out.println(10 / 0);// java.lang.ArithmeticException 当出现异常的运算条件时，抛出此异常

        // 举例 ArrayStoreException
        // ArrayStoreException: 当试图将错误类型的对象存储到对象数组中时抛出
        Object[] objArray = new String[3]; // 关键：声明为 Object[]，实际是 String[]
        objArray[0] = "Hello"; // 正确：存储 String 类型
        objArray[1] = "World"; // 正确：存储 String 类型
        objArray[2] = Integer.valueOf(10); // 运行时错误：Integer 不能存入 String[]
        // 上面这行会抛出: ArrayStoreException（运行时异常）
    }

    public void test2() {
        // 举例 ClassCastException
        // ClassCastException: 当试图将对象强制转换为不是它实际类型的子类时抛出
        Object obj = new String("Hello"); // Object 引用指向 String 对象
        String str = (String) obj; // ✅ 正确：实际是 String 类型
        System.out.println(str);

        Object numObj = new Integer(100); // Object 引用指向 Integer 对象
        String str2 = (String) numObj; // ❌ 运行时错误：Integer 不能转为 String
        // 上面这行会抛出: ClassCastException
    }

    public void test3() {
        // 举例 IllegalMonitorStateException
        // IllegalMonitorStateException: 当线程试图调用对象的 wait()/notify()/notifyAll()
        // 但该线程没有持有该对象的锁时抛出
        Object lock = new Object();

        // 错误示例1：没有 synchronized 就调用 wait()
        try {
            lock.wait(); // ❌ 运行时错误：没有获取对象锁
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // 上面这行会抛出: IllegalMonitorStateException

        // 错误示例2：在错误的对象上调用 notify()
        synchronized (lock) {
            Object anotherLock = new Object();
            anotherLock.notify(); // ❌ 运行时错误：持有 lock 的锁，但调用 anotherLock 的 notify()
        }
        // 上面这行会抛出: IllegalMonitorStateException

        // 正确用法
        synchronized (lock) {
            try {
                lock.wait(); // ✅ 正确：先获取锁，再调用 wait()
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void test4() {
        // 举例 IndexOutOfBoundsException
        // IndexOutOfBoundsException: 当试图访问数组的索引超出其边界时抛出
        int a[] = new int[2];
        System.out.println("Access element three :" + a[3]);
    }

    // throws
    public void readFile(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line = reader.readLine();
        while (line != null) {
            System.out.println(line);
            line = reader.readLine();
        }
        reader.close();
    }

    // finally 语句示例
    public void test5() {
        int a[] = new int[2];
        try {
            System.out.println("Access element three :" + a[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception thrown  :" + e);
        } finally {
            a[0] = 6;
            System.out.println("First element value: " + a[0]);
            System.out.println("The finally statement is executed");
        }
    }

    // 自定义异常
    public class CustomException extends Exception {
        public CustomException(String message) {
            super(message);
        }
    }
}