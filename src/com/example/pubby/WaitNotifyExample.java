package com.example.pubby;

public class WaitNotifyExample {
    private static final Object lock = new Object();
    private static boolean ready = false;

    public static void main(String[] args) {
        // 等待线程
        Thread waiter = new Thread(() -> {
            synchronized (lock) {
                while (!ready) {
                    try {
                        System.out.println("等待条件满足...");
                        lock.wait(); // 释放锁，等待
                        System.out.println("释放锁");
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                System.out.println("条件满足，继续执行！");
            }
        });

        // 通知线程
        Thread notifier = new Thread(() -> {
            try {
                Thread.sleep(1000); // 模拟耗时操作
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            synchronized (lock) {
                ready = true; // 修改条件
                lock.notify(); // 唤醒等待线程
                System.out.println("已通知等待线程");
            }
        });

        waiter.start();
        notifier.start();
    }

}
