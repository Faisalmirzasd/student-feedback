package com.feedbacksystem.student_feedback_system.Controller;

import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import com.feedbacksystem.student_feedback_system.dto.FacultyDashboardDTO;
import com.feedbacksystem.student_feedback_system.dto.FeedbackReplyDTO;
import com.feedbacksystem.student_feedback_system.dto.FeedbackRequestDTO;
import com.feedbacksystem.student_feedback_system.dto.FeedbackResponseDTO;
import com.feedbacksystem.student_feedback_system.dto.FeedbackViewDTO;
import com.feedbacksystem.student_feedback_system.service.FeedbackService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    // Endpoint to submit feedback by a student
    //Only student has access
    @PostMapping("/submit")
    public ResponseEntity<ResponseModel<FeedbackResponseDTO>> submitFeedback(
            @Valid @RequestBody FeedbackRequestDTO dto, Authentication authentication) {
        try { 
              String email = authentication.getName();
              ResponseModel<FeedbackResponseDTO> response = feedbackService.submitFeedback(dto,email);
              return ResponseEntity.ok(response);
        } 
        catch (Exception e) {
              return ResponseEntity.internalServerError()
              .body(new ResponseModel<>("Something went wrong while submitting feedback", false, null));
        }
    } 

    //Fetch faculty feedbacks by faculty Id
    //Only Faculty has access,"Faculty can only view their own feedback."
    @GetMapping("/faculty")
    public ResponseEntity<ResponseModel<List<FeedbackViewDTO>>> getFeedbacksForFaculty(Authentication authentication) {
       try { 
             String email = authentication.getName();
             ResponseModel<List<FeedbackViewDTO>> response = feedbackService.getOwnFeedback(email);
             return ResponseEntity.ok(response);
       } 
       catch (Exception e) {
            return ResponseEntity.internalServerError().body(
            new ResponseModel<>("Something went wrong while fetching feedbacks", false, null)
        );
       }
    }


    //Faculty Respond to its own Students Feedback
    //Only Faculty has access and can respond to thier own feedback
    @PostMapping("faculty/respond")
    public ResponseEntity<ResponseModel<String>> respondToFeedback(@Valid @RequestBody FeedbackReplyDTO dto, Authentication authentication,
                                                                    @RequestParam Long studentId)   {
       try { 
             String email = authentication.getName();
             ResponseModel<String> response = feedbackService.respondToFeedback(dto, email, studentId);
             return ResponseEntity.ok(response);
       } 
       catch (Exception e) {
             return ResponseEntity.internalServerError()
             .body(new ResponseModel<>("Something went wrong while responding to feedback", false, null));
    }


}   //Only faculty has access to this Api, faculty access their own dashboard
    @GetMapping("/faculty/dashboard")
    public ResponseEntity<ResponseModel<FacultyDashboardDTO>> getDashboard(Authentication authentication) {
       try {  
              String email = authentication.getName();
              ResponseModel<FacultyDashboardDTO> data = feedbackService.getFacultyDashboard(email);
              return ResponseEntity.ok(data);
       }
      catch(Exception e ){
              e.printStackTrace();
              return ResponseEntity.internalServerError()
              .body(new ResponseModel<>("Something went wrong while responding to feedback", false, null));

     }

}    //To export all the feedback to Csv
     //Only Admin has access
     @GetMapping("/export/CSV")
     public void exportFeedback(HttpServletResponse response) {
        try {   
                
                feedbackService.exportFeedbacksToCSV(response);;
        } 
        catch (IOException e) {
               e.printStackTrace();
               throw new RuntimeException("Failed to export feedback to CSV", e);
        }
    }


}

