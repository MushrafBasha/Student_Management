package com.project.stud_backend.mapper;

import com.project.stud_backend.dto.StudentDto;
import com.project.stud_backend.entity.Student;

public class StudentMapper {

    public static StudentDto mapToStudentDto(Student student){
        return new StudentDto(
            student.getId(),
            student.getFirstName(),
            student.getLastName(),
            student.getEmail()
        );
        
    }

    public static Student mapToStudent(StudentDto studentDto){
        return new Student(
            studentDto.getId(),
            studentDto.getFirstName(),
            studentDto.getLastName(),
            studentDto.getEmail()     
               );
    }
    
}
