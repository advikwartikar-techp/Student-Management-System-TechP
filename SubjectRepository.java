package com.example.studentapi.repository;

import com.example.studentapi.model.Subject;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class SubjectRepository {

    private final List<Subject> store = new ArrayList<>();
    private final AtomicLong idSequence = new AtomicLong(1);

    public Subject save(Subject subject) {
        subject.setId(idSequence.getAndIncrement());
        store.add(subject);
        return subject;
    }

    public List<Subject> findAll() {
        return new ArrayList<>(store);
    }

    public Optional<Subject> findById(Long id) {
        return store.stream().filter(s -> s.getId().equals(id)).findFirst();
    }
}
