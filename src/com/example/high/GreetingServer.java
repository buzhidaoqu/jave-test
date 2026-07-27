package com.example.high;

// 文件名 GreetingServer.java

import java.net.*;
import java.io.*;

public class GreetingServer extends Thread {
    private ServerSocket serverSocket;

    public GreetingServer(int port) throws IOException {
        serverSocket = new ServerSocket(port);
        serverSocket.setSoTimeout(10000);
    }

    public void run() {
        while (true) {
            try {
                System.out.println("等待远程连接，端口号为：" + serverSocket.getLocalPort() + "...");
                Socket clientSocket = serverSocket.accept();
                System.out.println("远程主机地址：" + clientSocket.getRemoteSocketAddress());

                // 为每个客户端创建新线程
                new Thread(() -> {
                    try (
                            DataInputStream in = new DataInputStream(clientSocket.getInputStream());
                            DataOutputStream out = new DataOutputStream(clientSocket.getOutputStream())) {
                        String input;
                        // 🔑 新增：持续读取直到收到特定字符（比如 "quit"）
                        while (true) {
                            input = in.readUTF(); // 阻塞等待客户端消息
                            System.out.println("收到客户端消息：" + input);

                            // 判断是否收到结束标记
                            if ("quit".equals(input)) {
                                out.writeUTF("收到结束信号，连接即将关闭");
                                break; // 退出内层循环，准备关闭连接
                            }

                            // 非结束消息，自动回复
                            out.writeUTF("已收到消息：" + input);
                        }

                        System.out.println("客户端 " + clientSocket.getRemoteSocketAddress() + " 已断开");
                        clientSocket.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }).start();

            } catch (IOException e) {
                e.printStackTrace();
                break;
            }
        }
    }

    public static void main(String[] args) {
        // int port = Integer.parseInt(args[0]);
        try {
            Thread t = new GreetingServer(6066);
            t.run();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
