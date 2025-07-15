package com.feedbacksystem.student_feedback_system.service;

import com.feedbacksystem.student_feedback_system.dto.UserResponseDTO;

import java.util.List;

import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;

public interface UserService {

    
    ResponseModel<List<UserResponseDTO>> getFacultyByCourse(Long courseId);



}
