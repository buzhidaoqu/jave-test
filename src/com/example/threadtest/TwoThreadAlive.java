package com.example.threadtest;

public class TwoThreadAlive extends Thread {
    public void run() {
        for (int i = 0; i < 10; i++) {
            printMsg(i);
        }
    }

    public void printMsg(int i) {
        Thread t = Thread.currentThread();
        String name = t.getName();
        System.out.println(i + ": name:=" + name);
    }

    public static void main(String[] args) {
        TwoThreadAlive tt = new TwoThreadAlive();
        tt.setName("Thread");
        System.out.println("before start(), tt.isAlive()=" + tt.isAlive());
        tt.start();
        System.out.println("just after start(), tt.isAlive()=" + tt.isAlive());
        for (int i = 0; i < 10; i++) {
            tt.printMsg(i);
        }
        System.out.println("The end of main(), tt.isAlive()=" + tt.isAlive());
    }
}
