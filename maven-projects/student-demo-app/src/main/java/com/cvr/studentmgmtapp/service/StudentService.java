package com.cvr.studentmgmtapp.service;

import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cvr.studentmgmtapp.model.Student;
import com.cvr.studentmgmtapp.repositoy.StudentRepository;
@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }
    public Optional<Student> findStudentById(int id) {
     
        return studentRepository.findById(id);
    }   
    public Optional<Student> findStudentByName(String name) {
        return studentRepository.findByName(name);
    }
    public List<Student> findStudentsByAgeLessThanEqual(int age) {
        return studentRepository.findByAgeLessThanEqual(age);
    }
}
