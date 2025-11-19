package com.project.stud_backend.service;

import java.util.List;

import com.project.stud_backend.dto.StudentDto;

public interface StudentService{
    StudentDto createStudent(StudentDto studentDto);

    StudentDto getStudentById(Long studentId);

    List<StudentDto> getAllStudent();


    StudentDto updateStudent(Long studentId, StudentDto updateStudent);

    void deleteStudent(Long studentId);
}
