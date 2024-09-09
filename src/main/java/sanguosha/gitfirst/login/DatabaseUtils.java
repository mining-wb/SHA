package sanguosha.gitfirst.login;

import java.sql.*;

public class DatabaseUtils {

    // MySQL数据库连接配置
    private static final String URL = "jdbc:mysql://localhost:3306/userdb?userSSL=true&useUnicode=true&characterEncoding=UTF8&serverTimezone=GMT";
    private static final String USER = "root";  // 替换为你的MySQL用户名
    private static final String PASSWORD = "123456";  // 替换为你的MySQL密码

    // 注册方法
    public static boolean register(String username, String password) {
        String sql = "INSERT INTO users(username, password) VALUES(?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);  // 你可以在这里进行加密
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 登录方法
    public static boolean login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();  // 如果找到用户，返回true
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
