package com.score.dao;
import com.score.model.User;
import com.score.util.DBBean;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    public User login(String username, String password) {
        User user = null;
        DBBean jdbc = new DBBean();
        ResultSet rs = jdbc.executeQuery("select * from user where username='"+username+"' and password='"+password+"'");
        try {
            if(rs!=null && rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setRealName(rs.getString("real_name"));
                user.setUserType(rs.getString("user_type"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return user;
    }
    public boolean checkUsernameExists(String username) {
        DBBean jdbc = new DBBean();
        ResultSet rs = jdbc.executeQuery("select * from user where username='"+username+"'");
        boolean exists = false;
        try 
        { 
        	if(rs!=null && rs.next()) 
        		exists = true; 
        	} catch (Exception e) 
        { 
        			e.printStackTrace(); 
        }
        jdbc.close();
        return exists;
    }
    public int getUserIdByUsername(String username) {
        int id = 0;
        DBBean jdbc = new DBBean();
        ResultSet rs = jdbc.executeQuery("select id from user where username='"+username+"'");
        try { 
        	if(rs!=null && rs.next()) id = rs.getInt("id"); 
        	} catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return id;
    }
    public User getStudentByUsername(String username) {
        User student = null;
        DBBean jdbc = new DBBean();
        ResultSet rs = jdbc.executeQuery("select id, username, real_name, user_type from user where username='"+username+"' and user_type='student'");
        try {
            if(rs!=null && rs.next()) {
                student = new User();
                student.setId(rs.getInt("id"));
                student.setUsername(rs.getString("username"));
                student.setRealName(rs.getString("real_name"));
                student.setUserType(rs.getString("user_type"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return student;
    }
    public List<User> getTeachers() {
        List<User> list = new ArrayList<>();
        DBBean jdbc = new DBBean();
        ResultSet rs = jdbc.executeQuery("select id, username, real_name, user_type from user where user_type='teacher' order by id");
        try {
            while(rs!=null && rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setRealName(rs.getString("real_name"));
                user.setUserType(rs.getString("user_type"));
                list.add(user);
            }
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return list;
    }
    public User getUserById(int id) {
        User user = null;
        DBBean jdbc = new DBBean();
        ResultSet rs = jdbc.executeQuery("select id, username, real_name, user_type from user where id=" + id);
        try {
            if(rs!=null && rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setRealName(rs.getString("real_name"));
                user.setUserType(rs.getString("user_type"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return user;
    }
    public int addUser(String username, String password, String realName, String userType) {
        DBBean jdbc = new DBBean();
        int result = jdbc.executeUpdate("insert into user(username,password,real_name,user_type) values('"+username+"','"+password+"','"+realName+"','"+userType+"')");
        jdbc.close();
        return result;
    }
}
