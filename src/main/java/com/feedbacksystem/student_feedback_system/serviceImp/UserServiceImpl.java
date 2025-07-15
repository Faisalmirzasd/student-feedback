package com.feedbacksystem.student_feedback_system.serviceImp;


import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import com.feedbacksystem.student_feedback_system.Utils.Role;
import com.feedbacksystem.student_feedback_system.dto.UserResponseDTO;
import com.feedbacksystem.student_feedback_system.entity.User;
import com.feedbacksystem.student_feedback_system.repository.UserRepository;
import com.feedbacksystem.student_feedback_system.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    //@Autowired
    //private PasswordEncoder passwordEncoder;
    
    @Override
    public ResponseModel<List<UserResponseDTO>> getFacultyByCourse(Long courseId) {
        List<User> faculties = userRepository.findByRoleAndCourseId(Role.FACULTY, courseId);
    
        if (faculties.isEmpty()) {
            return new ResponseModel<>("No faculty found for this course", false, null);
        }
        List<UserResponseDTO> responseList = faculties.stream()
             .map(faculty -> new UserResponseDTO(
                  faculty.getId(),
                  faculty.getName(),
                  faculty.getEmail(),
                  faculty.getRole(),
                  faculty.getCourse() != null ? faculty.getCourse().getName() : null
        ))
        .collect(Collectors.toList());
        return new ResponseModel<>("Faculties fetched successfully", true, responseList);
     }
}
