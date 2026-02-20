package com.example.studentapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class TeacherDto {

    public static class CreateRequest {

        @NotBlank(message = "Name is required")
        private String name;

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        private String email;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    public static class CreateResponse {
        private Long teacherId;

        public CreateResponse(Long teacherId) { this.teacherId = teacherId; }

        public Long getTeacherId() { return teacherId; }
    }

    public static class Summary {
        private Long teacherId;
        private String name;

        public Summary(Long teacherId, String name) {
            this.teacherId = teacherId;
            this.name = name;
        }

        public Long getTeacherId() { return teacherId; }
        public String getName() { return name; }
    }
}
