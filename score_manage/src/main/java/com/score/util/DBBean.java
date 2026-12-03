package com.score.util;
import java.sql.*;

public class DBBean {
    private String driver = "com.mysql.cj.jdbc.Driver";
    private String url = "jdbc:mysql://localhost:3306/score_manage?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false";
    private String user = "root";
    private String pwd = "259486lq."; // 改成你自己的MySQL密码
    private Connection conn = null;
    private Statement stmt = null;

    public DBBean() {
        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(url, user, pwd);
            stmt = conn.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public int executeUpdate(String sql) {
        try { return stmt.executeUpdate(sql); } catch (Exception e) { e.printStackTrace(); return 0; }
    }
    public ResultSet executeQuery(String sql) {
        try { return stmt.executeQuery(sql); } catch (Exception e) { e.printStackTrace(); return null; }
    }
    public void close() {
        try {
            if(stmt!=null) stmt.close();
            if(conn!=null) conn.close();
        } catch (Exception e) {}
    }
}
