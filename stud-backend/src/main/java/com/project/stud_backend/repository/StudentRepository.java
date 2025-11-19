package com.project.stud_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.stud_backend.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Long> {   

}
