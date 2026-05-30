package org.example.test;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static StudentDAO dao = new StudentDAO();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    listAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    enterScore();
                    break;
                case 6:
                    viewScore();
                    break;
                case 0:
                    System.out.println("感谢使用，再见！");
                    return;
                default:
                    System.out.println("输入无效，请重新选择");
            }
        }
    }
    
    private static void showMenu() {
        System.out.println("\n===== 学生成绩管理系统 =====");
        System.out.println("1. 添加学生");
        System.out.println("2. 查看所有学生");
        System.out.println("3. 按学号查询学生");
        System.out.println("4. 删除学生");
        System.out.println("5. 录入成绩");
        System.out.println("6. 查看学生成绩");
        System.out.println("0. 退出");
        System.out.print("请选择：");
    }
    
    private static void addStudent() {
        System.out.print("请输入姓名：");
        String name = scanner.nextLine();
        System.out.print("请输入班级：");
        String className = scanner.nextLine();
        
        Student student = new Student(name, className);
        if (dao.addStudent(student)) {
            System.out.println("✓ 添加成功！");
        } else {
            System.out.println("✗ 添加失败");
        }
    }
    
    private static void listAllStudents() {
        List<Student> list = dao.getAllStudents();
        if (list.isEmpty()) {
            System.out.println("暂无学生数据");
        } else {
            System.out.println("=== 学生列表 ===");
            for (Student s : list) {
                System.out.println(s);
            }
        }
    }
    
    private static void searchStudent() {
        System.out.print("请输入学号：");
        int id = getIntInput();
        Student s = dao.getStudentById(id);
        if (s != null) {
            System.out.println(s);
        } else {
            System.out.println("未找到该学生");
        }
    }
    
    private static void deleteStudent() {
        System.out.print("请输入要删除的学号：");
        int id = getIntInput();
        if (dao.deleteStudent(id)) {
            System.out.println("✓ 删除成功");
        } else {
            System.out.println("✗ 删除失败，请检查学号是否存在");
        }
    }
    
    private static void enterScore() {
        System.out.print("请输入学号：");
        int id = getIntInput();
        
        Student s = dao.getStudentById(id);
        if (s == null) {
            System.out.println("学生不存在");
            return;
        }
        
        System.out.print("请输入课程名称：");
        String course = scanner.nextLine();
        System.out.print("请输入成绩：");
        int score = getIntInput();
        
        if (dao.addScore(id, course, score)) {
            System.out.println("✓ 成绩录入成功");
        } else {
            System.out.println("✗ 录入失败");
        }
    }
    
    private static void viewScore() {
        System.out.print("请输入学号：");
        int id = getIntInput();
        
        Student s = dao.getStudentById(id);
        if (s == null) {
            System.out.println("学生不存在");
            return;
        }
        
        System.out.println("学生：" + s.getName());
        dao.viewScore(id);
    }
    
    private static int getIntInput() {
        while (true) {
            try {
                int num = Integer.parseInt(scanner.nextLine());
                return num;
            } catch (NumberFormatException e) {
                System.out.print("请输入有效数字：");
            }
        }
    }
}