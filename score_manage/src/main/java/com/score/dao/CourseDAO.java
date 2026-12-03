package com.score.dao;

import com.score.model.Course;
import com.score.model.Score;
import com.score.util.DBBean;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    public List<Course> getTeacherCourses(int teacherId) {
        List<Course> list = new ArrayList<>();
        DBBean jdbc = new DBBean();
        ResultSet rs = jdbc.executeQuery("select * from course where teacher_id=" + teacherId);
        try {
            while (rs != null && rs.next()) {
                Course c = new Course();
                c.setId(rs.getInt("id"));
                c.setCourseName(rs.getString("course_name"));
                c.setTerm(rs.getString("term"));
                list.add(c);
            }
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return list;
    }

    public Course getCourseById(int courseId) {
        Course c = null;
        DBBean jdbc = new DBBean();
        ResultSet rs = jdbc.executeQuery("select * from course where id=" + courseId);
        try {
            if (rs != null && rs.next()) {
                c = new Course();
                c.setId(rs.getInt("id"));
                c.setCourseName(rs.getString("course_name"));
                c.setTeacherId(rs.getInt("teacher_id"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return c;
    }

    public List<Course> getAllCoursesWithTeacher() {
        List<Course> list = new ArrayList<>();
        DBBean jdbc = new DBBean();
        String sql = "select c.id, c.course_name, c.term, c.teacher_id, u.real_name teacher_name "
                + "from course c inner join user u on c.teacher_id=u.id order by c.id";
        ResultSet rs = jdbc.executeQuery(sql);
        try {
            while(rs!=null && rs.next()) {
                Course c = new Course();
                c.setId(rs.getInt("id"));
                c.setCourseName(rs.getString("course_name"));
                c.setTerm(rs.getString("term"));
                c.setTeacherId(rs.getInt("teacher_id"));
                c.setTeacherName(rs.getString("teacher_name"));
                list.add(c);
            }
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return list;
    }

    public int addCourse(String courseName, String term, int teacherId) {
        DBBean jdbc = new DBBean();
        int result = jdbc.executeUpdate("insert into course(course_name,term,teacher_id) values('"+courseName+"','"+term+"',"+teacherId+")");
        jdbc.close();
        return result;
    }

    public int updateCourseTeacher(int courseId, int teacherId) {
        DBBean jdbc = new DBBean();
        int result = jdbc.executeUpdate("update course set teacher_id="+teacherId+" where id="+courseId);
        jdbc.close();
        return result;
    }

    public int getCourseCount(int teacherId) {
        int count = 0;
        DBBean jdbc = new DBBean();
        ResultSet rs = jdbc.executeQuery("select count(*) cnt from course where teacher_id=" + teacherId);
        try {
            if (rs != null && rs.next()) count = rs.getInt("cnt");
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return count;
    }

    public float[] getCourseStats(int teacherId) {
        float[] stats = new float[2];
        DBBean jdbc = new DBBean();
        String sql = "select count(s.id) total, "
                + "sum(if(s.total_score<60,1,0)) fail "
                + "from score s "
                + "inner join course c on s.course_id=c.id "
                + "where c.teacher_id=" + teacherId;        
        ResultSet rs = jdbc.executeQuery(sql);
        try {
            if (rs != null && rs.next()) {
                stats[0] = rs.getInt("total");
                stats[1] = rs.getInt("fail");
            }
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return stats;
    }

    public List<Score> getAllTeacherScores(int teacherId) {
        List<Score> list = new ArrayList<>();
        DBBean jdbc = new DBBean();
        String sql = "select s.*, u.real_name student_name, u.username student_no, c.course_name "
                + "from score s "
                + "inner join user u on s.student_id=u.id "
                + "inner join course c on s.course_id=c.id "
                + "where c.teacher_id=" + teacherId;        ResultSet rs = jdbc.executeQuery(sql);
        try {
            while (rs != null && rs.next()) {
                Score sc = new Score();
                sc.setStudentName(rs.getString("student_name"));
                sc.setStudentNo(rs.getString("student_no"));
                sc.setCourseName(rs.getString("course_name"));
                sc.setDailyScore(rs.getFloat("daily_score"));
                sc.setFinalScore(rs.getFloat("final_score"));
                sc.setTotalScore(rs.getFloat("total_score"));
                list.add(sc);
            }
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return list;
    }
}
