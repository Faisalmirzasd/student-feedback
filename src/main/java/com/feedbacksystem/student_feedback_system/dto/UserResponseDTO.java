package com.feedbacksystem.student_feedback_system.dto;


import com.feedbacksystem.student_feedback_system.Utils.Role;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class UserResponseDTO {

    private Long id;
    private String name;
    private String email; //Can be omitted in response
    private Role role;    //can be omitted in response
    private String courseName;
    
    public UserResponseDTO(Long id, String name, Role role, String courseName) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.courseName = courseName;
    }

    
}



