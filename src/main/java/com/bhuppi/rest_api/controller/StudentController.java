package com.bhuppi.rest_api.controller;

import com.bhuppi.rest_api.dto.AddStudentRequestDTO;
import com.bhuppi.rest_api.dto.StudentDto;
import com.bhuppi.rest_api.entity.Student;
import com.bhuppi.rest_api.repository.StudentRepository;
import com.bhuppi.rest_api.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/")
    public ResponseEntity<List<StudentDto>> getStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudent(@PathVariable Long id) {
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(id));
        return ResponseEntity.ok(studentService.getStudentById(id));
    }


    @PostMapping("/new")
    public ResponseEntity<StudentDto> createStudent(@RequestBody @Valid AddStudentRequestDTO addStudentRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody @Valid AddStudentRequestDTO addStudentRequestDTO) {
        return ResponseEntity.ok(studentService.updateStudent(id, addStudentRequestDTO));
    }

    @PatchMapping("{id}")
    public ResponseEntity<StudentDto> patchStudent(@PathVariable Long id, @Valid @RequestBody Map<String, Object> patchRequest) {
        return ResponseEntity.ok(studentService.patchStudent(id, patchRequest));
    }
}
