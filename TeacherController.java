package com.example.studentapi.controller;

import com.example.studentapi.dto.TeacherDto;
import com.example.studentapi.exception.ResourceNotFoundException;
import com.example.studentapi.model.Teacher;
import com.example.studentapi.repository.SubjectRepository;
import com.example.studentapi.repository.TeacherRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/teachers")
public class TeacherController {

    private final TeacherRepository teacherRepository;
    private final SubjectRepository subjectRepository;

    public TeacherController(TeacherRepository teacherRepository, SubjectRepository subjectRepository) {
        this.teacherRepository = teacherRepository;
        this.subjectRepository = subjectRepository;
    }

    // POST /api/v1/teachers
    @PostMapping
    public ResponseEntity<TeacherDto.CreateResponse> createTeacher(
            @Valid @RequestBody TeacherDto.CreateRequest request) {

        Teacher teacher = new Teacher(null, request.getName(), request.getEmail());
        Teacher saved = teacherRepository.save(teacher);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new TeacherDto.CreateResponse(saved.getId()));
    }

    // GET /api/v1/teachers
    @GetMapping
    public ResponseEntity<List<TeacherDto.Summary>> getTeachers(
            @RequestParam(required = false) Long subjectId) {

        List<TeacherDto.Summary> summaries = teacherRepository.findAll(subjectId)
                .stream()
                .map(t -> new TeacherDto.Summary(t.getId(), t.getName()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(summaries);
    }

    // DELETE /api/v1/teachers/{teacherId}
    @DeleteMapping("/{teacherId}")
    public ResponseEntity<Void> deleteTeacher(@PathVariable Long teacherId) {
        teacherRepository.findById(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + teacherId));

        teacherRepository.deleteById(teacherId);
        return ResponseEntity.noContent().build();
    }

    // PUT /api/v1/teachers/{teacherId}/subjects/{subjectId}
    @PutMapping("/{teacherId}/subjects/{subjectId}")
    public ResponseEntity<Map<String, String>> assignSubject(
            @PathVariable Long teacherId,
            @PathVariable Long subjectId) {

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + teacherId));

        subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + subjectId));

        if (!teacher.getSubjectIds().contains(subjectId)) {
            teacher.getSubjectIds().add(subjectId);
        }

        return ResponseEntity.ok(Map.of("message", "Subject assigned"));
    }
}
