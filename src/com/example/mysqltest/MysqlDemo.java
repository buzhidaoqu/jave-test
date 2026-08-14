package com.example.mysqltest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;

public class MysqlDemo {
    private static final String URL = "jdbc:mysql://localhost:3306/jizhe";
    private static final String USER = "root";
    private static final String PASSWORD = "jz123456";

    public static void main(String[] args) throws SQLException {
        // testConnection();
        // testQuery();
        // testPreparedStatement("2");
        testUpdate();
    }

    // 建立连结
    public static void testConnection() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.println("数据库连接成功！");
            System.out.println("数据库: " + conn.getCatalog());
        } catch (SQLException e) {
            System.out.println("连接失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // 查询
    public static void testQuery() throws SQLException {
        String sql = "SELECT id, username, email FROM user";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String username = rs.getString("username");
                String email = rs.getString("email");
                System.out.printf("ID: %d, 用户名: %s, 邮箱: %s\n", id, username, email);
            }
        }
    }

    // 参数化查询（防注入）
    public static void testPreparedStatement(String searchId) throws SQLException {
        String sql = "SELECT id, username, email, created_at, updated_at FROM user WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, searchId); // 绑定第 1 个 ? 参数

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String username = rs.getString("username");
                    String email = rs.getString("email");
                    Timestamp createdAt = rs.getObject("created_at", Timestamp.class);
                    Timestamp updatedAt = rs.getObject("updated_at", Timestamp.class);
                    System.out.printf("ID: %d, 用户名: %s, 邮箱: %s, 创建时间: %s, 更新时间: %s\n", id, username, email, createdAt,
                            updatedAt);
                }
            }
        }
    }

    // 插入数据
    public static void testInsert() throws SQLException {
        // 1.写SQL模板，?占位符，只是字符串，没有访问数据库
        String sql = "INSERT INTO classes (name, school_id) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD); // 2.建立和数据库连接
                // 3.把sql模板发给MySQL，做预编译，只是编译，**还没有插入数据**
                PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, "初二2班"); // 4.给第1个?赋值，内存操作，没发数据库
            pstmt.setInt(2, 1); // 5.给第2个?赋值，内存操作，没发数据库

            // =====👉这里才真正把参数传给MySQL，执行INSERT，**真正插入数据到数据库**=====
            int rows = pstmt.executeUpdate();

            System.out.println("插入了 " + rows + " 行");

            // 6.读取刚刚生成的自增主键，查询结果，不是插入
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    System.out.println("新记录ID: " + keys.getInt(1));
                }
            }
        }
    }

    // 更新数据
    public static void testUpdate() throws SQLException {
        String sql = "UPDATE classes SET name = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "初二4班");
            pstmt.setInt(2, 1);

            int rows = pstmt.executeUpdate();
            System.out.println("更新了 " + rows + " 行");
        }
    }

    // 批量操作
    public static void testBatch() throws SQLException {

    }
}
