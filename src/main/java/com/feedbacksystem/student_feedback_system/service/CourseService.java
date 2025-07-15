package com.feedbacksystem.student_feedback_system.service;

import java.util.List;

import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import com.feedbacksystem.student_feedback_system.dto.CourseRequestDTO;
import com.feedbacksystem.student_feedback_system.dto.CourseResponseDTO;

public interface CourseService {

    ResponseModel<CourseResponseDTO> createCourse(CourseRequestDTO course);

    ResponseModel<List<CourseResponseDTO>> getAllCourses();

    ResponseModel<CourseResponseDTO> getCourseById(Long id);
}
