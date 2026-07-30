package com.example.high;

import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class GetIP {
    public static void main(String[] args) {
        // getIP();
        try {
            // getLocalIP();
            // getRemoteFileSize();
            // getRemoteFileDate();
            // getRemoteFileHeaders();
            parseURL();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getIP() {
        try {
            InetAddress address = InetAddress.getByName("www.runoob.com");
            System.out.println(address.getHostName() + "=" + address.getHostAddress());
        } catch (UnknownHostException e) {
            System.exit(2);
        }
    }

    public static void getLocalIP() throws UnknownHostException {
        // 获取本地主机对象
        InetAddress localHost = InetAddress.getLocalHost();
        System.out.println(localHost);
        // 获取主机名
        String hostName = localHost.getHostName();
        System.out.println("主机名: " + hostName);

        // 获取IP地址
        String hostAddress = localHost.getHostAddress();
        System.out.println("IP地址: " + hostAddress);
    }

    // 获取远程文件大小
    public static void getRemoteFileSize() throws Exception {
        int size;
        URL url = new URL("http://www.runoob.com/wp-content/themes/runoob/assets/img/newlogo.png");
        URLConnection conn = url.openConnection();
        size = conn.getContentLength();
        if (size < 0)
            System.out.println("无法获取文件大小。");
        else
            System.out.println("文件大小为：" + size + " bytes");
        conn.getInputStream().close();
    }

    // 获取 URL响应头的日期信息
    public static void getRemoteFileDate() throws Exception {
        URL url = new URL("http://www.runoob.com");
        HttpURLConnection httpCon = (HttpURLConnection) url.openConnection();
        long date = httpCon.getDate();
        if (date == 0)
            System.out.println("无法获取信息。");
        else {
            Date dateObj = new Date(date);
            String strDateFormat = "yyyy-MM-dd HH:mm:ss";
            SimpleDateFormat sdf = new SimpleDateFormat(strDateFormat);
            System.out.println(sdf.format(dateObj));
            // System.out.println("Date: " + dateObj);
        }

    }

    // 获取 URL 响应头信息
    public static void getRemoteFileHeaders() throws Exception {
        URL url = new URL("http://www.runoob.com");
        HttpURLConnection httpCon = (HttpURLConnection) url.openConnection();
        System.out.println("响应头信息:");
        for (String key : httpCon.getHeaderFields().keySet()) {
            System.out.println(key + ": " + httpCon.getHeaderField(key));
        }
    }
    // 解析 URL

    public static void parseURL() throws Exception {
        URL url = new URL("http://www.runoob.com/html/html-tutorial.html");
        System.out.println("URL 是 " + url.toString());
        System.out.println("协议是 " + url.getProtocol());
        System.out.println("文件名是 " + url.getFile());
        System.out.println("主机是 " + url.getHost());
        System.out.println("路径是 " + url.getPath());
        System.out.println("端口号是 " + url.getPort());
        System.out.println("默认端口号是 "
                + url.getDefaultPort());
    }

}
