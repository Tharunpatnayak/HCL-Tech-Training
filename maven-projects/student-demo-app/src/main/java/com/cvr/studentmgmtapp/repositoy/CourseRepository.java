package com.cvr.studentmgmtapp.repositoy;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cvr.studentmgmtapp.model.Course;
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByTitle(String title);
    public List<Course> findByCreditsLessThanEqual(int credits);
}