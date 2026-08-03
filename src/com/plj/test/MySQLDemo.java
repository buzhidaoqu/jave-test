package com.plj.test;

import java.sql.*;

public class MySQLDemo {

    // 数据库连接信息（根据你的实际情况修改）
    private static final String URL = "jdbc:mysql://localhost:3306/jizhe";
    private static final String USER = "root";
    private static final String PASSWORD = "jz123456";

    public static void main(String[] args) {
        // 1. 测试连接
        testConnection();

        // 2. 查询示例
        // queryExample();

        // 3. 插入示例
        // insertExample();

        // 4. 更新示例
        // updateExample();

        // 5. 删除示例
        // deleteExample();
    }

    /**
     * 测试数据库连接
     */
    public static void testConnection() {
        // try-with-resources 自动关闭连接
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("数据库连接成功！");
            System.out.println("数据库: " + conn.getCatalog());
        } catch (SQLException e) {
            System.out.println("连接失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 查询示例
     */
    public static void queryExample() {
        String sql = "SELECT id, name, age FROM users";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                System.out.printf("ID: %d, Name: %s, Age: %d%n", id, name, age);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * 参数化查询（防SQL注入）
     */
    public static void preparedQueryExample(String searchName) {
        String sql = "SELECT id, name, age FROM users WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, searchName);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    System.out.printf("ID: %d, Name: %s, Age: %d%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * 插入示例
     */
    public static void insertExample() {
        String sql = "INSERT INTO users (name, age) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, "张三");
            pstmt.setInt(2, 25);

            int rows = pstmt.executeUpdate();
            System.out.println("插入了 " + rows + " 行");

            // 获取自增主键
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    System.out.println("新记录ID: " + keys.getInt(1));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * 更新示例
     */
    public static void updateExample() {
        String sql = "UPDATE users SET age = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, 30);
            pstmt.setInt(2, 1);

            int rows = pstmt.executeUpdate();
            System.out.println("更新了 " + rows + " 行");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * 删除示例
     */
    public static void deleteExample() {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, 1);

            int rows = pstmt.executeUpdate();
            System.out.println("删除了 " + rows + " 行");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * 事务示例
     */
    public static void transactionExample() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            conn.setAutoCommit(false); // 关闭自动提交

            try (PreparedStatement pstmt1 = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance - 100 WHERE id = ?");
                    PreparedStatement pstmt2 = conn.prepareStatement(
                            "UPDATE accounts SET balance = balance + 100 WHERE id = ?")) {

                pstmt1.setInt(1, 1);
                pstmt1.executeUpdate();

                pstmt2.setInt(1, 2);
                pstmt2.executeUpdate();

                conn.commit(); // 提交事务
                System.out.println("转账成功！");

            } catch (SQLException e) {
                conn.rollback(); // 回滚
                System.out.println("转账失败，已回滚");
                throw e;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
