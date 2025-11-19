package com.project.stud_backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.stud_backend.dto.StudentDto;
import com.project.stud_backend.service.StudentService;

import lombok.AllArgsConstructor;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;


    //Build add Student rest API
   @PostMapping
    public ResponseEntity<StudentDto> createStudent(@RequestBody StudentDto studentDto){
        StudentDto savedStudent =studentService.createStudent(studentDto);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // build get student rest api 
   @GetMapping("{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable("id") Long studentId){
        StudentDto studentDto =studentService.getStudentById(studentId);
        return new ResponseEntity<>(studentDto,HttpStatus.OK);   
    }
     
    //build get all student

    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudent(){
        List<StudentDto> student = studentService.getAllStudent();
        return new ResponseEntity<>(student, HttpStatus.OK);
    }


    // build update student rest api 
     @PutMapping("{id}")
     public ResponseEntity<StudentDto> updateStudent(@PathVariable("id") Long studentId, @RequestBody StudentDto updatedStudent){
     
        StudentDto studentDto = studentService.updateStudent(studentId, updatedStudent);
        return  new ResponseEntity<>(studentDto, HttpStatus.OK);
    }

    // build delete student rest api 
    @DeleteMapping("{id}")
    public ResponseEntity <String> deleteStudent(@PathVariable("id") Long studentId){
     studentService.deleteStudent(studentId);
     return ResponseEntity.ok("Student Deleted Successfully!");
    }

}
