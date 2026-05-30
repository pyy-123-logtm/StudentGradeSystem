package org.example.test;

public class Student {
    private int id;
    private String name;
    private String className;
    
    // 构造方法（不带id，用于新增）
    public Student(String name, String className) {
        this.name = name;
        this.className = className;
    }
    
    // 构造方法（带id，用于查询）
    public Student(int id, String name, String className) {
        this.id = id;
        this.name = name;
        this.className = className;
    }
    
    // Getter 和 Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    
    @Override
    public String toString() {
        return "学号: " + id + " | 姓名: " + name + " | 班级: " + className;
    }
}