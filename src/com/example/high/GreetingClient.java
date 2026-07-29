// 文件名 GreetingClient.java
package com.example.high;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class GreetingClient {
    public static void main(String[] args) {
        GreetingClient client = new GreetingClient();
        client.test1(new String[] { "localhost", "6066" });
    }

    public void test1(String[] args) {
        String serverName = args[0];
        int port = Integer.parseInt(args[1]);
        System.out.println("连接到主机：" + serverName + " ，端口号：" + port);

        try (
                Socket clientSocket = new Socket(serverName, port);
                DataOutputStream out = new DataOutputStream(clientSocket.getOutputStream());
                DataInputStream in = new DataInputStream(clientSocket.getInputStream());
                Scanner scanner = new Scanner(System.in)) {
            System.out.println("远程主机地址：" + clientSocket.getRemoteSocketAddress());
            System.out.println("已连接到服务器，输入消息发送（输入 quit 断开连接）：");

            // 创建独立线程监听服务器响应
            Thread responseListener = new Thread(() -> {
                try {
                    String response;
                    while (!clientSocket.isClosed()) {
                        response = in.readUTF(); // 阻塞等待服务器响应
                        System.out.println("\n📩 服务器响应：" + response);
                        System.out.print("> "); // 提示用户继续输入
                    }
                } catch (EOFException e) {
                    // 服务器主动断开连接
                    System.out.println("\n⚠️ 服务器已断开连接");
                } catch (IOException e) {
                    // 连接正常关闭时忽略
                }
            });
            responseListener.start();

            // 主线程处理用户输入
            String input;
            while (true) {
                System.out.print("> ");
                input = scanner.nextLine();

                if ("quit".equalsIgnoreCase(input)) {
                    out.writeUTF(input);
                    Thread.sleep(100); // 等待响应
                    clientSocket.close();
                    System.out.println("正在断开连接...");
                    break;
                }

                out.writeUTF(input);
            }

            System.out.println("连接已断开");
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}