package com.bhuppi.rest_api.service.impl;

import com.bhuppi.rest_api.dto.AddStudentRequestDTO;
import com.bhuppi.rest_api.dto.StudentDto;
import com.bhuppi.rest_api.entity.Student;
import com.bhuppi.rest_api.repository.StudentRepository;
import com.bhuppi.rest_api.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students
                .stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("student not found with id : " + id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDTO addStudentRequestDTO) {
        Student newStudent = modelMapper.map(addStudentRequestDTO, Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("student not found with id : " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDTO addStudentRequestDTO) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("student not found with id : " + id));
        modelMapper.map(addStudentRequestDTO, student); //update the whole student obj
        studentRepository.save(student); // save the student obj
        return modelMapper.map(student, StudentDto.class); // send studentDTO by mapping
    }

    @Override
    public StudentDto patchStudent(Long id, Map<String, Object> patchRequest) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("student not found with id : " + id));
        patchRequest.forEach((field, value) -> {
            switch (field) {
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("unknown field: " + field);
            }
        });
        studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }
}
