package com.example.studentapi.model;

import java.util.ArrayList;
import java.util.List;

public class Teacher {

    private Long id;
    private String name;
    private String email;
    private List<Long> subjectIds = new ArrayList<>();

    public Teacher() {}

    public Teacher(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<Long> getSubjectIds() { return subjectIds; }
    public void setSubjectIds(List<Long> subjectIds) { this.subjectIds = subjectIds; }
}
