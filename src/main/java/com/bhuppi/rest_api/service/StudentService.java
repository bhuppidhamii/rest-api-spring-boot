package com.bhuppi.rest_api.service;

import com.bhuppi.rest_api.dto.AddStudentRequestDTO;
import com.bhuppi.rest_api.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDTO addStudentRequestDTO);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDTO addStudentRequestDTO);

    StudentDto patchStudent(Long id, Map<String, Object> patchRequest);
}
