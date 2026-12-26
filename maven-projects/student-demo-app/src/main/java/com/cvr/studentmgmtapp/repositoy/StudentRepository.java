package com.cvr.studentmgmtapp.repositoy;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cvr.studentmgmtapp.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    Optional<Student> findByName(String name);
    List<Student> findByAgeLessThanEqual(int age);
}