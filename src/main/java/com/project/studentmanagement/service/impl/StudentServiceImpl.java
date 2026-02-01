package com.project.studentmanagement.service.impl;

import com.project.studentmanagement.dto.StudentDTO;
import com.project.studentmanagement.entity.Student;
import com.project.studentmanagement.exception.ResourceNotFoundException;
import com.project.studentmanagement.repository.StudentRepository;
import com.project.studentmanagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {


    private final StudentRepository   studentRepository;
    //Mapper Entity to DTO
    private StudentDTO mapToDTO(Student student){
            return new StudentDTO(student.getId(),student.getName(),student.getEmail(),student.getCourse(),student.getAge());
    }

    //Mapper DTO to Entity
    private Student mapToEntity(StudentDTO studentdto){
        return new Student(studentdto.getId(),studentdto.getName(),studentdto.getEmail(),studentdto.getCourse(),studentdto.getAge());
    }


    @Override
    public StudentDTO createStudent(StudentDTO studentDTO) {
        Student studentcreate = mapToEntity(studentDTO);
        return mapToDTO(studentRepository.save(studentcreate));
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Student studentgetID = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
        return mapToDTO(studentgetID);
    }

    @Override
    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {
        Student studentupdate = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
       studentupdate.setName(studentDTO.getName());
       studentupdate.setEmail(studentDTO.getEmail());
       studentupdate.setAge(studentDTO.getAge());
        return mapToDTO(studentRepository.save(studentupdate));
    }

    @Override
    public void deleteStudent(Long id) {
        if(!studentRepository.existsById(id)){
            throw new ResourceNotFoundException("Student not found with id " + id);
        }
        studentRepository.deleteById(id);

    }
}
