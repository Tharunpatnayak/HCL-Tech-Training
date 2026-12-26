package com.cvr;

public class Student {
    private int stuId;
    private String stuName;
    private int age;
    private String course;
    private Department department;
    public Student(int stuId,String stuName,int age,String course,Department department){
        this.stuId=stuId;
        this.stuName=stuName;
        this.age=age;
        this.course=course;
        this.department=department;
    }
    public void displayStudent(){
        System.out.println("student Id:"+stuId);
         System.out.println("student name:"+stuName);
          System.out.println("age:"+age);
           System.out.println("course:"+course);
            System.out.println("department :"+department.getDeptName());
            System.out.println("------------------------");
    }
}
