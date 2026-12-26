package com.cvr;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
Department d1=new Department(101,"CSE","Venu","Block A");
Department d2=new Department(102,"ECE","Ramu","Block B");
Student s1=new Student(1,"Rahul",21,"B.Tech",d1);
Student s2=new Student(1,"Kiran",22,"B.Tech",d2);
Student s3=new Student(1,"Suresh",23,"B.Tech",d1);
System.out.println("Student management system");
s1.displayStudent();
s2.displayStudent();
s3.displayStudent();
    }
}
