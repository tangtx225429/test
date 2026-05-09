package com.example.enroll;

import java.util.Objects;

/**
 * 选课记录实体类
 */
public class EnrollRecord {
    /** 学生ID，格式：S+6位数字 */
    private String studentId;

    /** 课程ID，格式：C+6位数字 */
    private String courseId;

    /** 课程名称 */
    private String courseName;

    /** 课程类型：公共课/专业课/选修课 */
    private String courseType;

    public EnrollRecord() {
    }

    /** 全参构造器 */
    public EnrollRecord(String studentId, String courseId, String courseName) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.courseName = courseName;
    }

    /** 全参构造器（含课程类型） */
    public EnrollRecord(String studentId, String courseId, String courseName, String courseType) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseType = courseType;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseType() {
        return courseType;
    }

    public void setCourseType(String courseType) {
        this.courseType = courseType;
    }

    /** 重写toString方法，满足输出格式要求 */
    @Override
    public String toString() {
        return String.format("学生ID：%s，课程ID：%s，课程名称：%s，课程类型：%s", studentId, courseId, courseName, courseType);
    }

    /**
     * 仅以 studentId + courseId 判断记录是否相等（用于去重）
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EnrollRecord that = (EnrollRecord) o;
        return Objects.equals(studentId, that.studentId) && Objects.equals(courseId, that.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId, courseId);
    }
}
