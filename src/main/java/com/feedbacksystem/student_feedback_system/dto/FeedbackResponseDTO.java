package com.feedbacksystem.student_feedback_system.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackResponseDTO {

    private Long id;
    private int rating;
    private String comment;
    private String facultyName;
    private String studentName;
    private String courseName;
    private String feedbackResponse;
    //private String response;

}
