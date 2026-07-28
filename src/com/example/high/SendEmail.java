package com.example.high;

import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class SendEmail {
    public static void main(String[] args) {
        // 收件人电子邮箱
        String to = "2409894177@qq.com";

        // 发件人电子邮箱
        String from = "2841737234@qq.com";

        // QQ邮箱 SMTP 服务器配置
        String host = "smtp.qq.com";
        int port = 587;

        // 获取系统属性
        Properties properties = System.getProperties();

        // 配置邮件服务器
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", port);
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.ssl.protocols", "TLSv1.2");

        // 创建会话（带身份验证）
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                // 使用授权码登录，不是QQ密码
                return new PasswordAuthentication(from, "rohqyopaonsedgjb");
            }
        });

        // 开启调试模式（可选，便于排查问题）
        session.setDebug(true);

        try {
            // 创建邮件消息
            MimeMessage message = new MimeMessage(session);

            // 设置发件人
            message.setFrom(new InternetAddress(from));

            // 设置收件人
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));

            // 设置邮件主题
            message.setSubject("测试邮件 - Java发送", "UTF-8");

            // 设置邮件内容（支持中文）
            message.setText("你好！\n\n这是一封通过 Java 程序发送的测试邮件。\n\n祝好！", "UTF-8");

            // 发送邮件
            Transport.send(message);
            System.out.println("=====================================");
            System.out.println("邮件发送成功！");
            System.out.println("发件人: " + from);
            System.out.println("收件人: " + to);
            System.out.println("=====================================");

        } catch (MessagingException e) {
            System.out.println("=====================================");
            System.out.println("邮件发送失败！");
            System.out.println("错误信息: " + e.getMessage());
            System.out.println("=====================================");
            e.printStackTrace();
        }
    }
}