package com.example.pubby;

public class MyRunnable implements Runnable {
    private volatile boolean running;

    @Override
    public void run() {
        running = true;
        while (running) {
            System.out.println("MyRunnable run");
        }
    }

    public void stop() {
        running = false;
    }
}
