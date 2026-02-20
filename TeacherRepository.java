package com.example.studentapi.repository;

import com.example.studentapi.model.Teacher;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class TeacherRepository {

    private final List<Teacher> store = new ArrayList<>();
    private final AtomicLong idSequence = new AtomicLong(1);

    public Teacher save(Teacher teacher) {
        teacher.setId(idSequence.getAndIncrement());
        store.add(teacher);
        return teacher;
    }

    public List<Teacher> findAll(Long subjectId) {
        return store.stream()
                .filter(t -> subjectId == null || t.getSubjectIds().contains(subjectId))
                .collect(Collectors.toList());
    }

    public Optional<Teacher> findById(Long id) {
        return store.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public void deleteById(Long id) {
        store.removeIf(t -> t.getId().equals(id));
    }
}
