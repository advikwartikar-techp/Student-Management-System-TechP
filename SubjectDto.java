package com.example.studentapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SubjectDto {

    public static class CreateRequest {

        @NotBlank(message = "Subject name is required")
        private String name;

        @NotNull(message = "Credits are required")
        @Min(value = 1, message = "Credits must be at least 1")
        private Integer credits;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public Integer getCredits() { return credits; }
        public void setCredits(Integer credits) { this.credits = credits; }
    }

    public static class CreateResponse {
        private Long subjectId;

        public CreateResponse(Long subjectId) { this.subjectId = subjectId; }

        public Long getSubjectId() { return subjectId; }
    }

    public static class Summary {
        private Long subjectId;
        private String name;

        public Summary(Long subjectId, String name) {
            this.subjectId = subjectId;
            this.name = name;
        }

        public Long getSubjectId() { return subjectId; }
        public String getName() { return name; }
    }

    public static class Detail {
        private Long subjectId;
        private String name;
        private Integer credits;

        public Detail(Long subjectId, String name, Integer credits) {
            this.subjectId = subjectId;
            this.name = name;
            this.credits = credits;
        }

        public Long getSubjectId() { return subjectId; }
        public String getName() { return name; }
        public Integer getCredits() { return credits; }
    }
}
