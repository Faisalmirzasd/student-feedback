package com.feedbacksystem.student_feedback_system.serviceImp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import com.feedbacksystem.student_feedback_system.dto.CourseRequestDTO;
import com.feedbacksystem.student_feedback_system.dto.CourseResponseDTO;
import com.feedbacksystem.student_feedback_system.entity.Course;
import com.feedbacksystem.student_feedback_system.repository.CourseRepository;
import com.feedbacksystem.student_feedback_system.service.CourseService;

@Service
public class CourseServiceImp implements CourseService {
    
    @Autowired
    private CourseRepository courseRepository;

    @Override
    public ResponseModel<CourseResponseDTO> createCourse(CourseRequestDTO courseRequestDto) {
         if (courseRepository.existsByName(courseRequestDto.getName().trim().toUpperCase())) {
            return new ResponseModel<>("Course already exists", false, null);
         } 
             Course course = new Course();
             course.setName(courseRequestDto.getName().trim().toUpperCase());
             Course savedCourse=courseRepository.save(course);
        
        return new ResponseModel<CourseResponseDTO>("Course Created Successfully", true, new CourseResponseDTO(savedCourse.getId(), savedCourse.getName()));
    }

    @Override
    public ResponseModel<List<CourseResponseDTO>> getAllCourses() {
        List<Course> courses = courseRepository.findAll();
        if(courses.isEmpty()){
            return new ResponseModel<>("No courses Found", false, null);
        }

          List<CourseResponseDTO> dtos = courses.stream()
                 .map(course -> new CourseResponseDTO(course.getId(), course.getName()))
                .collect(Collectors.toList());

        return new ResponseModel<>("Courses fetched successfully", true, dtos);
    }

    @Override
    public ResponseModel<CourseResponseDTO> getCourseById(Long id) {
           Course course = courseRepository.findById(id)
                .orElse(null);

        if (course == null) {
            return new ResponseModel<>("Course not found", false, null);
        }

        CourseResponseDTO dto = new CourseResponseDTO(course.getId(), course.getName());
        return new ResponseModel<>("Course fetched successfully", true, dto);
    }
    

}
