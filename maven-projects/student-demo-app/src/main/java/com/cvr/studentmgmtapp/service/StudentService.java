package com.cvr.studentmgmtapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cvr.studentmgmtapp.model.Student;
import com.cvr.studentmgmtapp.repositoy.StudentRepository;

import jakarta.transaction.Transactional;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @Transactional
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }
    public Optional<Student> findStudentById(long studentId) {
        return studentRepository.findById(studentId);
    }
    public Optional<Student> findStudentByName(String name) {
        return studentRepository.findByName(name);
    }
    public List<Student> findStudentsByAgeLessThanEqual(int age) {
        return studentRepository.findByAgeLessThanEqual(age);
    }
    @Transactional
    public List<Student> findStudentsByCourse(com.cvr.studentmgmtapp.model.Course course) {
        return studentRepository.findByCourse(course);
    }

}