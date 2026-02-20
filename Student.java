package com.example.studentapi.model;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Integer age;
    private Long departmentId;
    private List<Long> enrolledSubjectIds = new ArrayList<>();

    public Student() {}

    public Student(Long id, String firstName, String lastName, String email, Integer age, Long departmentId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.departmentId = departmentId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

    public List<Long> getEnrolledSubjectIds() { return enrolledSubjectIds; }
    public void setEnrolledSubjectIds(List<Long> enrolledSubjectIds) { this.enrolledSubjectIds = enrolledSubjectIds; }
}
