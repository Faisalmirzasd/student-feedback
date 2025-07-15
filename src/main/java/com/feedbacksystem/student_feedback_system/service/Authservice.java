package com.feedbacksystem.student_feedback_system.service;

import java.util.List;

import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import com.feedbacksystem.student_feedback_system.dto.UserRequestDTO;
import com.feedbacksystem.student_feedback_system.dto.UserResponseDTO;

public interface Authservice {
    
    ResponseModel<UserResponseDTO> registerStudent(UserRequestDTO userRequestDTO);
    ResponseModel<UserResponseDTO> registerFaculty(UserRequestDTO userRequestDTO);




}
