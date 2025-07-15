package com.feedbacksystem.student_feedback_system.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackViewDTO {

    
    private Long feedbackId;
    private String studentName;
    private int rating;
    private String comment;

   
}
