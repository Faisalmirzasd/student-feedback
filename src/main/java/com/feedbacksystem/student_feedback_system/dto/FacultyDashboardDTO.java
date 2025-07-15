package com.feedbacksystem.student_feedback_system.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class FacultyDashboardDTO {
    
    private long totalFeedbacks;
    private double averageRating;
}

