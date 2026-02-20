package com.example.studentapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StudentDto {

    // --- Request DTOs ---

    public static class CreateRequest {

        @NotBlank(message = "First name is required")
        private String firstName;

        @NotBlank(message = "Last name is required")
        private String lastName;

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        private String email;

        @NotNull(message = "Age is required")
        @Min(value = 1, message = "Age must be positive")
        private Integer age;

        @NotNull(message = "Department ID is required")
        private Long departmentId;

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
    }

    public static class UpdateRequest {

        private String firstName;
        private String lastName;

        @Min(value = 1, message = "Age must be positive")
        private Integer age;

        private Long departmentId;

        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }

        public String getLastName() { return lastName; }
        public void setLastName(String lastName) { this.lastName = lastName; }

        public Integer getAge() { return age; }
        public void setAge(Integer age) { this.age = age; }

        public Long getDepartmentId() { return departmentId; }
        public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }
    }

    // --- Response DTOs ---

    public static class CreateResponse {
        private Long studentId;

        public CreateResponse(Long studentId) { this.studentId = studentId; }

        public Long getStudentId() { return studentId; }
    }

    public static class Summary {
        private Long studentId;
        private String firstName;

        public Summary(Long studentId, String firstName) {
            this.studentId = studentId;
            this.firstName = firstName;
        }

        public Long getStudentId() { return studentId; }
        public String getFirstName() { return firstName; }
    }

    public static class Detail {
        private Long studentId;
        private String firstName;
        private Integer age;

        public Detail(Long studentId, String firstName, Integer age) {
            this.studentId = studentId;
            this.firstName = firstName;
            this.age = age;
        }

        public Long getStudentId() { return studentId; }
        public String getFirstName() { return firstName; }
        public Integer getAge() { return age; }
    }
}
