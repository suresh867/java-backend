package com.project.studentmanagement.repository;

import com.project.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



    @Repository
    public interface StudentRepository extends JpaRepository<Student, Long> {
        boolean existsByEmail(String email); // for validations
    }



