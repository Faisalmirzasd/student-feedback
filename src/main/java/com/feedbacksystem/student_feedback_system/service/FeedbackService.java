package com.feedbacksystem.student_feedback_system.service;

import java.io.IOException;
import java.util.List;
import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import com.feedbacksystem.student_feedback_system.dto.FacultyDashboardDTO;
import com.feedbacksystem.student_feedback_system.dto.FeedbackReplyDTO;
import com.feedbacksystem.student_feedback_system.dto.FeedbackRequestDTO;
import com.feedbacksystem.student_feedback_system.dto.FeedbackResponseDTO;
import com.feedbacksystem.student_feedback_system.dto.FeedbackViewDTO;

import jakarta.servlet.http.HttpServletResponse;

public interface FeedbackService {
    ResponseModel<FeedbackResponseDTO> submitFeedback(FeedbackRequestDTO dto, String email);
    ResponseModel<List<FeedbackViewDTO>> getOwnFeedback(String email);
    ResponseModel<String> respondToFeedback(FeedbackReplyDTO dto, String email,Long studentId);
    ResponseModel<FacultyDashboardDTO> getFacultyDashboard(String email);
    void exportFeedbacksToCSV(HttpServletResponse response) throws IOException;



}
