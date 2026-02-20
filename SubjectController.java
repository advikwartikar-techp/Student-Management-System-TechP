package com.example.studentapi.controller;

import com.example.studentapi.dto.SubjectDto;
import com.example.studentapi.exception.ResourceNotFoundException;
import com.example.studentapi.model.Subject;
import com.example.studentapi.repository.SubjectRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/subjects")
public class SubjectController {

    private final SubjectRepository subjectRepository;

    public SubjectController(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    // POST /api/v1/subjects
    @PostMapping
    public ResponseEntity<SubjectDto.CreateResponse> createSubject(
            @Valid @RequestBody SubjectDto.CreateRequest request) {

        Subject subject = new Subject(null, request.getName(), request.getCredits());
        Subject saved = subjectRepository.save(subject);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new SubjectDto.CreateResponse(saved.getId()));
    }

    // GET /api/v1/subjects
    @GetMapping
    public ResponseEntity<List<SubjectDto.Summary>> getAllSubjects() {
        List<SubjectDto.Summary> summaries = subjectRepository.findAll()
                .stream()
                .map(s -> new SubjectDto.Summary(s.getId(), s.getName()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(summaries);
    }

    // GET /api/v1/subjects/{subjectId}
    @GetMapping("/{subjectId}")
    public ResponseEntity<SubjectDto.Detail> getSubjectById(@PathVariable Long subjectId) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + subjectId));

        return ResponseEntity.ok(
                new SubjectDto.Detail(subject.getId(), subject.getName(), subject.getCredits()));
    }
}
