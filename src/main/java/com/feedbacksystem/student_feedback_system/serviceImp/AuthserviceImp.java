package com.feedbacksystem.student_feedback_system.serviceImp;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import com.feedbacksystem.student_feedback_system.Utils.Role;
import com.feedbacksystem.student_feedback_system.dto.UserRequestDTO;
import com.feedbacksystem.student_feedback_system.dto.UserResponseDTO;
import com.feedbacksystem.student_feedback_system.entity.Course;
import com.feedbacksystem.student_feedback_system.entity.User;
import com.feedbacksystem.student_feedback_system.repository.CourseRepository;
import com.feedbacksystem.student_feedback_system.repository.UserRepository;
import com.feedbacksystem.student_feedback_system.service.Authservice;

@Service
public class AuthserviceImp implements Authservice {
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;



    @Override
    public ResponseModel<UserResponseDTO> registerStudent(UserRequestDTO dto) {

        // Email uniqueness check
        if (userRepository.existsByEmail(dto.getEmail().trim().toLowerCase())) {
            return new ResponseModel<>("Email already registered", false, null);
        }

        // Validate course
        Optional<Course> courseOpt = courseRepository.findById(dto.getCourseId());
        if (courseOpt.isEmpty()) {
            return new ResponseModel<>("Invalid course selected", false, null);
        }

        // Create user
        User user = new User();
        user.setName(dto.getName().trim());
        user.setEmail(dto.getEmail().trim().toLowerCase());
        user.setPassword(bCryptPasswordEncoder.encode(dto.getPassword())); 
        user.setRole(Role.STUDENT);
        user.setCourse(courseOpt.get());

        User savedUser = userRepository.save(user);

        UserResponseDTO response = new UserResponseDTO(
            savedUser.getId(),
            savedUser.getName(),
            savedUser.getEmail(),
            savedUser.getRole(),
            savedUser.getCourse().getName()
        );

        return new ResponseModel<>("Student registered successfully", true, response);
    }

    @Override
    public ResponseModel<UserResponseDTO> registerFaculty(UserRequestDTO dto) {

        // Email uniqueness check
        if (userRepository.existsByEmail(dto.getEmail().trim().toLowerCase())) {
            return new ResponseModel<>("Email already registered", false, null);
        }

         Optional<Course> courseOpt = courseRepository.findById(dto.getCourseId());
        if (courseOpt.isEmpty()) {
            return new ResponseModel<>("Invalid course selected", false, null);
        }
      
        User user = new User();
        user.setName(dto.getName().trim());
        user.setEmail(dto.getEmail().trim().toLowerCase());
        user.setPassword(bCryptPasswordEncoder.encode(dto.getPassword())); 
        user.setRole(Role.FACULTY);
        user.setCourse(courseOpt.get());

        User savedUser = userRepository.save(user);
        //String courseName = savedUser.getCourse() != null ? savedUser.getCourse().getName() : null;

        UserResponseDTO response = new UserResponseDTO(
            savedUser.getId(),
            savedUser.getName(),
            savedUser.getEmail(),
            savedUser.getRole(),
            savedUser.getCourse().getName()
            
        );

        return new ResponseModel<>("Faculty registered successfully", true, response);
    }

   

}
