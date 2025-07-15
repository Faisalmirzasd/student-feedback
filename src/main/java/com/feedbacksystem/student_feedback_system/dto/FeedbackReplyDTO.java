package com.feedbacksystem.student_feedback_system.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackReplyDTO {

    

    @NotBlank(message = "Response message cannot be blank")
    private String response;
}
