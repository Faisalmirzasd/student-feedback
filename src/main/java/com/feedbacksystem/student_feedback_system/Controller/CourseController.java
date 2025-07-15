package com.feedbacksystem.student_feedback_system.Controller;

import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import com.feedbacksystem.student_feedback_system.dto.CourseRequestDTO;
import com.feedbacksystem.student_feedback_system.dto.CourseResponseDTO;
import com.feedbacksystem.student_feedback_system.service.CourseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;
    
    //Only Admin has access
    @PostMapping("/create")
    public ResponseEntity<ResponseModel<CourseResponseDTO>> createCourse(@Valid @RequestBody CourseRequestDTO courseRequestDto) {
        try {
            ResponseModel<CourseResponseDTO> response = courseService.createCourse(courseRequestDto);
            return ResponseEntity.status(response.isSuccess() ? 201 : 400).body(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ResponseModel<>("Something went wrong while creating course", false, null));
        }
    }
    
    //Public Access
    @GetMapping
    public ResponseEntity<ResponseModel<List<CourseResponseDTO>>> getAllCourses() {
        try {
            ResponseModel<List<CourseResponseDTO>> response = courseService.getAllCourses();
            return ResponseEntity.status(response.isSuccess() ? 200 : 404).body(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ResponseModel<>("Something went wrong while fetching courses", false, null));
        }
    }
    
    //Public Access
    @GetMapping("/{id}")
    public ResponseEntity<ResponseModel<CourseResponseDTO>> getCourseById(@PathVariable Long id) {
        try {
            ResponseModel<CourseResponseDTO> response = courseService.getCourseById(id);
            return ResponseEntity.status(response.isSuccess() ? 200 : 404).body(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ResponseModel<>("Something went wrong while fetching course", false, null));
        }
    }
}

