package com.example.studentapi.controller;

import com.example.studentapi.dto.ApiResponse;
import com.example.studentapi.dto.StudentDto;
import com.example.studentapi.exception.DuplicateResourceException;
import com.example.studentapi.exception.ResourceNotFoundException;
import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // POST /api/v1/students
    @PostMapping
    public ResponseEntity<ApiResponse<StudentDto.CreateResponse>> createStudent(
            @Valid @RequestBody StudentDto.CreateRequest request) {

        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Student with email '" + request.getEmail() + "' already exists");
        }

        Student student = new Student(null, request.getFirstName(), request.getLastName(),
                request.getEmail(), request.getAge(), request.getDepartmentId());
        Student saved = studentRepository.save(student);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(new StudentDto.CreateResponse(saved.getId())));
    }

    // GET /api/v1/students
    @GetMapping
    public ResponseEntity<?> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) Long departmentId) {

        List<StudentDto.Summary> summaries = studentRepository.findAll(departmentId, page, size)
                .stream()
                .map(s -> new StudentDto.Summary(s.getId(), s.getFirstName()))
                .collect(Collectors.toList());

        if (summaries.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(Map.of("data", summaries));
    }

    // GET /api/v1/students/{studentId}
    @GetMapping("/{studentId}")
    public ResponseEntity<StudentDto.Detail> getStudent(@PathVariable Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        return ResponseEntity.ok(
                new StudentDto.Detail(student.getId(), student.getFirstName(), student.getAge()));
    }

    // PUT /api/v1/students/{studentId}
    @PutMapping("/{studentId}")
    public ResponseEntity<Map<String, String>> updateStudent(
            @PathVariable Long studentId,
            @Valid @RequestBody StudentDto.UpdateRequest request) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        if (request.getFirstName() != null) student.setFirstName(request.getFirstName());
        if (request.getLastName() != null) student.setLastName(request.getLastName());
        if (request.getAge() != null) student.setAge(request.getAge());
        if (request.getDepartmentId() != null) student.setDepartmentId(request.getDepartmentId());

        return ResponseEntity.ok(Map.of("message", "Student updated successfully"));
    }

    // DELETE /api/v1/students/{studentId}
    @DeleteMapping("/{studentId}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long studentId) {
        studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        studentRepository.deleteById(studentId);
        return ResponseEntity.noContent().build();
    }
}
