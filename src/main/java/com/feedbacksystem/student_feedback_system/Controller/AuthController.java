package com.feedbacksystem.student_feedback_system.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import com.feedbacksystem.student_feedback_system.dto.LoginPayload;
import com.feedbacksystem.student_feedback_system.dto.UserRequestDTO;
import com.feedbacksystem.student_feedback_system.dto.UserResponseDTO;
import com.feedbacksystem.student_feedback_system.entity.User;
import com.feedbacksystem.student_feedback_system.security.CustomUserDetails;
import com.feedbacksystem.student_feedback_system.service.Authservice;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
   
    @Autowired
    private Authservice authService;
    
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private BCryptPasswordEncoder encoder;
    
    


    // Student Registration
    @PostMapping("/register-student")
    public ResponseEntity<ResponseModel<UserResponseDTO>> registerStudent(@Valid @RequestBody UserRequestDTO requestDTO) {
        try {
            ResponseModel<UserResponseDTO> response = authService.registerStudent(requestDTO);
            return ResponseEntity.ok(response);
        } 
        catch (Exception e) {
              return ResponseEntity.internalServerError()
                   .body(new ResponseModel<>("Something went wrong while registering student", false, null));
        }
    }

    // Faculty Registration (by admin)
    @PostMapping("/register-faculty")
    public ResponseEntity<ResponseModel<UserResponseDTO>> registerFaculty(@Valid @RequestBody UserRequestDTO requestDTO) {
       try {
           ResponseModel<UserResponseDTO> response = authService.registerFaculty(requestDTO);
           return ResponseEntity.ok(response);
       } 
       catch(Exception e){
            return ResponseEntity.internalServerError()
                .body(new ResponseModel<>("Something went wrong while registering student", false, null));
        }
    }
    
     @PostMapping("/login")
    public ResponseModel<?> login(@RequestBody LoginPayload request,HttpServletRequest httpRequest) {

       /*  boolean match = encoder.matches("adnan123", "$2a$10$AoPJxeZFrjCKLigOI84xxu397Z2JeBlA6/1psXaSgJlTEI5VHEyoO");
        System.out.println(match); */

        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        //created session and store security context to it
        HttpSession session = httpRequest.getSession(true);
        session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());


        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();
            UserResponseDTO response = new UserResponseDTO(
            user.getId(),
            user.getName(),
            //user.getEmail(),
            user.getRole(),
            user.getCourse() != null ? user.getCourse().getName() : null
        );

        return new ResponseModel<>("Login successful", true, response);

       
        
}



}
