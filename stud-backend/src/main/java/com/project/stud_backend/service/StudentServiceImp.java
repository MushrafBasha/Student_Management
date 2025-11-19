package com.project.stud_backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.project.stud_backend.dto.StudentDto;
import com.project.stud_backend.entity.Student;
import com.project.stud_backend.expection.ResourceNotFound;
import com.project.stud_backend.mapper.StudentMapper;
import com.project.stud_backend.repository.StudentRepository;

import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class StudentServiceImp implements StudentService {
    private StudentRepository studentRepository;

    @Override
    public StudentDto createStudent(StudentDto studentDto) {
        Student student = StudentMapper.mapToStudent(studentDto);
        Student createStudent =studentRepository.save(student);
        return StudentMapper.mapToStudentDto(createStudent);
    }

    @Override
    public StudentDto getStudentById(Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFound("Student is not exist with given Id:"+studentId));
        return StudentMapper.mapToStudentDto(student);
    }

   @Override
public List<StudentDto> getAllStudent() {
    List<Student> student = studentRepository.findAll();
    return student.stream()
            .map(StudentMapper::mapToStudentDto)
            .collect(Collectors.toList());
}


   @Override
   public StudentDto updateStudent(Long studentId, StudentDto updateStudent) {
    Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFound("Student in not exist with given Id: "+studentId));

    student.setFirstName(updateStudent.getFirstName());
    student.setLastName(updateStudent.getLastName());
    student.setEmail(updateStudent.getEmail());

    Student updatedStudent = studentRepository.save(student);
    return StudentMapper.mapToStudentDto(updatedStudent);
     

}

   @Override
   public void deleteStudent(Long studentId) {
     Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFound("Student in not exist with given Id: "+studentId));
     studentRepository.deleteById(studentId);
    
   }

    
}
