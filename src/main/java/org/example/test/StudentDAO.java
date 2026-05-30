package org.example.test;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    
    // 1. 添加学生
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO student(name, class_name) VALUES(?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getClassName());
            int affected = pstmt.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            System.out.println("添加失败：" + e.getMessage());
            return false;
        }
    }
    
    // 2. 查询所有学生
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT id, name, class_name FROM student";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("class_name")
                );
                list.add(s);
            }
        } catch (SQLException e) {
            System.out.println("查询失败：" + e.getMessage());
        }
        return list;
    }
    
    // 3. 根据学号查询学生
    public Student getStudentById(int id) {
        String sql = "SELECT id, name, class_name FROM student WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("class_name")
                );
            }
        } catch (SQLException e) {
            System.out.println("查询失败：" + e.getMessage());
        }
        return null;
    }
    
    // 4. 删除学生
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM student WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int affected = pstmt.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            System.out.println("删除失败：" + e.getMessage());
            return false;
        }
    }
    
    // 5. 录入成绩
    public boolean addScore(int studentId, String course, int score) {
        String sql = "INSERT INTO score(student_id, course, score) VALUES(?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            pstmt.setString(2, course);
            pstmt.setInt(3, score);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("录入成绩失败：" + e.getMessage());
            return false;
        }
    }
    
    // 6. 查看学生成绩（带平均分）
    public void viewScore(int studentId) {
        String sql = "SELECT course, score FROM score WHERE student_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            
            int total = 0;
            int count = 0;
            System.out.println("=== 成绩单 ===");
            while (rs.next()) {
                String course = rs.getString("course");
                int score = rs.getInt("score");
                System.out.println(course + " : " + score);
                total += score;
                count++;
            }
            if (count > 0) {
                System.out.println("平均分：" + (total / count));
            } else {
                System.out.println("暂无成绩记录");
            }
        } catch (SQLException e) {
            System.out.println("查询成绩失败：" + e.getMessage());
        }
    }
}