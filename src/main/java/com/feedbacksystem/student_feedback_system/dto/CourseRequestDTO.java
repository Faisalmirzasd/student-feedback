package com.feedbacksystem.student_feedback_system.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class CourseRequestDTO {

    @NotBlank(message = "Course name is required")
    private String name;
}
