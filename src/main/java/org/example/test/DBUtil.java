package org.example.test;

import java.sql.*;

public class DBUtil {
    // 👇 改成你自己的数据库配置
    private static final String URL = "jdbc:mysql://localhost:3306/grade_system?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";      // 你的MySQL用户名
    private static final String PASSWORD = "123456"; // 你的MySQL密码
    
    // 获取数据库连接
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    // 关闭连接
    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
        try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
        try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
    }
}