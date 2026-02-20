package com.example.studentapi.controller;

import com.example.studentapi.exception.ResourceNotFoundException;
import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;
import com.example.studentapi.repository.SubjectRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/students")
public class EnrollmentController {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    public EnrollmentController(StudentRepository studentRepository, SubjectRepository subjectRepository) {
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }

    // POST /api/v1/students/{studentId}/subjects/{subjectId}
    @PostMapping("/{studentId}/subjects/{subjectId}")
    public ResponseEntity<Map<String, String>> enrollStudent(
            @PathVariable Long studentId,
            @PathVariable Long subjectId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + subjectId));

        if (!student.getEnrolledSubjectIds().contains(subjectId)) {
            student.getEnrolledSubjectIds().add(subjectId);
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Enrollment successful"));
    }
}
