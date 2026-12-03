package com.score.dao;
import com.score.model.Score;
import com.score.util.DBBean;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ScoreDAO {
    public List<Score> getCourseStudentScores(int courseId) {
        List<Score> list = new ArrayList<>();
        DBBean jdbc = new DBBean();
        String sql = "select s.*, u.real_name student_name, u.username student_no "
                + "from score s "
                + "inner join user u on s.student_id = u.id "
                + "where s.course_id = " + courseId;

        ResultSet rs = jdbc.executeQuery(sql);        
     	try {
            while(rs!=null && rs.next()) {
                Score sc = new Score();
                sc.setId(rs.getInt("id"));
                sc.setStudentId(rs.getInt("student_id"));
                sc.setStudentName(rs.getString("student_name"));
                sc.setStudentNo(rs.getString("student_no"));
                sc.setDailyScore(rs.getFloat("daily_score"));
                sc.setFinalScore(rs.getFloat("final_score"));
                sc.setTotalScore(rs.getFloat("total_score"));
                list.add(sc);
            }
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return list;
    }
    public int updateScore(int scoreId, int courseId, float dailyScore, float finalScore) {
        float total = dailyScore*0.3f + finalScore*0.7f;
        DBBean jdbc = new DBBean();
        String sql = "update score "
                + "set daily_score = " + dailyScore + ", "
                + "final_score = " + finalScore + ", "
                + "total_score = " + total + " "
                + "where id = " + scoreId + " "
                + "and course_id = " + courseId;

        int result = jdbc.executeUpdate(sql);
        jdbc.close();
        return result;
    }
    public boolean existsScore(int studentId, int courseId) {
        boolean exists = false;
        DBBean jdbc = new DBBean();
        String sql = "select id from score "
                + "where student_id = " + studentId + " "
                + "and course_id = " + courseId;

        ResultSet rs = jdbc.executeQuery(sql);        
        try { if(rs!=null && rs.next()) exists = true; } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return exists;
    }
    public int addScore(int studentId, int courseId) {
        DBBean jdbc = new DBBean();
        int result = jdbc.executeUpdate("insert into score(student_id,course_id,daily_score,final_score,total_score) values("+studentId+","+courseId+",0,0,0)");
        jdbc.close();
        return result;
    }
    public List<Integer> getStudentCourseIds(int studentId) {
        List<Integer> ids = new ArrayList<>();
        DBBean jdbc = new DBBean();
        ResultSet rs = jdbc.executeQuery("select course_id from score where student_id=" + studentId);
        try {
            while(rs!=null && rs.next()) {
                ids.add(rs.getInt("course_id"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        jdbc.close();
        return ids;
    }
    public int removeStudentFromCourse(int studentId, int courseId) {
        DBBean jdbc = new DBBean();
        int result = jdbc.executeUpdate("delete from score where student_id=" + studentId + " and course_id=" + courseId);
        jdbc.close();
        return result;
    }
    public List<Score> getStudentAllScores(int studentId) {
        List<Score> list = new ArrayList<>();
        DBBean jdbc = new DBBean();
        ResultSet rs = jdbc.executeQuery("select s.*,c.course_name from score s inner join course c on s.course_id=c.id where s.student_id="+studentId);
        try {
            while(rs!=null && rs.next()) {
                Score sc = new Score();
                sc.setId(rs.getInt("id"));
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
