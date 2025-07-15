package com.feedbacksystem.student_feedback_system.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import com.feedbacksystem.student_feedback_system.dto.UserResponseDTO;
import com.feedbacksystem.student_feedback_system.service.UserService;



@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;
    
    //Access to all
    @GetMapping("/faculties/by-course/{courseId}")
    public ResponseEntity<ResponseModel<List<UserResponseDTO>>> getFacultiesByCourse(@PathVariable Long courseId) {
        try {
          ResponseModel<List<UserResponseDTO>> response = userService.getFacultyByCourse(courseId);
          return ResponseEntity.ok(response);
       } 
       catch(Exception e) {
         return ResponseEntity.internalServerError()
                .body(new ResponseModel<>("Internal server occured", false, null));
       }
   }
 
}
