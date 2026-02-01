package com.project.studentmanagement.service;

import com.project.studentmanagement.dto.StudentDTO;

import java.util.List;

public interface StudentService {

    StudentDTO createStudent(StudentDTO studentDTO);

    List<StudentDTO> getAllStudents();

    StudentDTO getStudentById(Long id);

    StudentDTO updateStudent(Long id, StudentDTO studentDTO);

    void deleteStudent(Long id);

//when we create and update db we need to pass student object retrieve student object
//when we get all items in a table then no request simply get all object in list
//when we pass id and get student object request is id and response is student object
//when we delete the student we need to pass id no response

}
