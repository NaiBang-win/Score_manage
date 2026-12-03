package com.score.model;

public class Score {
    // 基础字段（最开始就有的）
    private int id;
    private int studentId;
    private int courseId;
    private float dailyScore;
    private float finalScore;
    private float totalScore;

    // 新增的展示字段（你之前旧版里没写这几个！就是报红的根源）
    private String studentName;
    private String studentNo;
    private String courseName;

    // 下面是所有字段的get/set方法
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
    public float getDailyScore() { return dailyScore; }
    public void setDailyScore(float dailyScore) { this.dailyScore = dailyScore; }
    public float getFinalScore() { return finalScore; }
    public void setFinalScore(float finalScore) { this.finalScore = finalScore; }
    public float getTotalScore() { return totalScore; }
    public void setTotalScore(float totalScore) { this.totalScore = totalScore; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
}
