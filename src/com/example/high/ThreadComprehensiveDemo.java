package com.example.high;

import java.util.LinkedList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Warehouse {
    private LinkedList<Integer> products = new LinkedList<>();
    private static final int MAX_SIZE = 5;
    private volatile boolean running = true;

    public synchronized void produce(int productId) throws InterruptedException {
        while (products.size() >= MAX_SIZE && running) {
            System.out.println("仓库已满，生产者等待...");
            wait();
        }

        if (!running)
            return;

        products.add(productId);
        System.out.println(Thread.currentThread().getName() +
                " 生产了产品: " + productId + " | 仓库数量: " + products.size());

        notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (products.isEmpty() && running) {
            System.out.println("仓库已空，消费者等待...");
            wait();
        }

        if (!running && products.isEmpty())
            return -1;

        int productId = products.removeFirst();
        System.out.println(Thread.currentThread().getName() +
                " 消费了产品: " + productId + " | 仓库数量: " + products.size());

        notifyAll();
        return productId;
    }

    public void stop() {
        running = false;
        synchronized (this) {
            notifyAll();
        }
    }
}

class DeadlockDemo {
    private static final Lock lockA = new ReentrantLock();
    private static final Lock lockB = new ReentrantLock();

    public static void wrongOrder() {
        new Thread(() -> {
            lockA.lock();
            try {
                System.out.println("Thread1: 持有锁A，等待锁B...");
                Thread.sleep(100);
                lockB.lock();
                try {
                    System.out.println("Thread1: 成功获取两个锁");
                } finally {
                    lockB.unlock();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lockA.unlock();
            }
        }, "Deadlock-Thread1").start();

        new Thread(() -> {
            lockB.lock();
            try {
                System.out.println("Thread2: 持有锁B，等待锁A...");
                Thread.sleep(100);
                lockA.lock();
                try {
                    System.out.println("Thread2: 成功获取两个锁");
                } finally {
                    lockA.unlock();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lockB.unlock();
            }
        }, "Deadlock-Thread2").start();
    }

    public static void correctOrder() {
        new Thread(() -> {
            lockA.lock();
            try {
                System.out.println("Thread-Safe1: 持有锁A");
                Thread.sleep(100);
                lockB.lock();
                try {
                    System.out.println("Thread-Safe1: 成功获取两个锁");
                } finally {
                    lockB.unlock();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lockA.unlock();
            }
        }, "Safe-Thread1").start();

        new Thread(() -> {
            lockA.lock();
            try {
                System.out.println("Thread-Safe2: 持有锁A");
                Thread.sleep(100);
                lockB.lock();
                try {
                    System.out.println("Thread-Safe2: 成功获取两个锁");
                } finally {
                    lockB.unlock();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lockA.unlock();
            }
        }, "Safe-Thread2").start();
    }
}

public class ThreadComprehensiveDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. 线程同步与线程间通信演示 ===");

        Warehouse warehouse = new Warehouse();

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    warehouse.produce(i);
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            System.out.println("生产者完成生产任务");
        }, "生产者");

        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    warehouse.consume();
                    Thread.sleep(800);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            System.out.println("消费者完成消费任务");
        }, "消费者");

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        // System.out.println("\n=== 2. 避免死锁（正确示例） ===");
        // DeadlockDemo.correctOrder();
        // Thread.sleep(500);

        // System.out.println("\n=== 3. 线程控制演示 ===");

        // Warehouse controlledWarehouse = new Warehouse();

        // Thread controlledProducer = new Thread(() -> {
        // int i = 1;
        // while (true) {
        // try {
        // controlledWarehouse.produce(i++);
        // Thread.sleep(300);
        // } catch (InterruptedException e) {
        // break;
        // }
        // }
        // System.out.println("受控生产者已停止");
        // }, "受控生产者");

        // controlledProducer.start();
        // Thread.sleep(2000);

        // controlledWarehouse.stop();
        // controlledProducer.join();

        // System.out.println("\n=== 演示完成 ===");
    }
}