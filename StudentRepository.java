package com.example.studentapi.repository;

import com.example.studentapi.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class StudentRepository {

    private final List<Student> store = new ArrayList<>();
    private final AtomicLong idSequence = new AtomicLong(1);

    public Student save(Student student) {
        student.setId(idSequence.getAndIncrement());
        store.add(student);
        return student;
    }

    public List<Student> findAll(Long departmentId, int page, int size) {
        return store.stream()
                .filter(s -> departmentId == null || departmentId.equals(s.getDepartmentId()))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }

    public Optional<Student> findById(Long id) {
        return store.stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    public boolean existsByEmail(String email) {
        return store.stream().anyMatch(s -> s.getEmail().equalsIgnoreCase(email));
    }

    public void deleteById(Long id) {
        store.removeIf(s -> s.getId().equals(id));
    }
}
