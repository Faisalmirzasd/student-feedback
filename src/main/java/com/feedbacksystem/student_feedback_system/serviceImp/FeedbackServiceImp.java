package com.feedbacksystem.student_feedback_system.serviceImp;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import com.feedbacksystem.student_feedback_system.Utils.Role;
import com.feedbacksystem.student_feedback_system.dto.FacultyDashboardDTO;
import com.feedbacksystem.student_feedback_system.dto.FeedbackReplyDTO;
import com.feedbacksystem.student_feedback_system.dto.FeedbackRequestDTO;
import com.feedbacksystem.student_feedback_system.dto.FeedbackResponseDTO;
import com.feedbacksystem.student_feedback_system.entity.Course;
import com.feedbacksystem.student_feedback_system.entity.Feedback;
import com.feedbacksystem.student_feedback_system.entity.User;
import com.feedbacksystem.student_feedback_system.repository.CourseRepository;
import com.feedbacksystem.student_feedback_system.repository.FeedbackRepository;
import com.feedbacksystem.student_feedback_system.repository.UserRepository;
import com.feedbacksystem.student_feedback_system.service.FeedbackService;
import com.opencsv.CSVWriter;
import jakarta.servlet.http.HttpServletResponse;
import com.feedbacksystem.student_feedback_system.dto.FeedbackViewDTO;


@Service
public class FeedbackServiceImp implements FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public ResponseModel<FeedbackResponseDTO> submitFeedback(FeedbackRequestDTO dto, String email) {
        try {
            
            // Validate student
            Optional<User> studentOpt = userRepository.findByEmail(email);
             if (!studentOpt.map(f->Role.STUDENT.equals(f.getRole())).orElse(false)) {
                return new ResponseModel<>("Invalid student", false, null);
            }
            User student = studentOpt.get();  //safe because passed above

            //validating course
            Optional<Course> courseOpt = courseRepository.findById(dto.getCourseId());
            if (courseOpt.isEmpty()) {
                return new ResponseModel<>("Invalid course", false, null);
            }

            // Validate faculty
            Optional<User> facultyOpt = userRepository.findById(dto.getFacultyId());
            if (!facultyOpt.map(f->Role.FACULTY.equals(f.getRole())).orElse(false)) {
                return new ResponseModel<>("Invalid faculty", false, null);
            }
            User faculty = facultyOpt.get();


            Course course = courseOpt.get();

            //Ensuring student is enrolled in the course
            if (!Objects.equals(student.getCourse().getId(), course.getId())) {
                return new ResponseModel<>("Student is not enrolled in the selected course", false, null);
            }
        
            //Ensuring faculty is assigned to the course
            if (!Objects.equals(faculty.getCourse().getId(), course.getId())) {
                return new ResponseModel<>("Faculty is not assigned to the selected course", false, null);
            }

            //Checking if the feedback already sumbitted by student
            if (feedbackRepository.findByFacultyIdAndStudentId(faculty.getId(), student.getId()).isPresent()) {
                return new ResponseModel<>("Feedback already submitted", false, null);
            }
            Feedback feedback = new Feedback();
            feedback.setRating(dto.getRating());
            feedback.setComment(dto.getComment());
            feedback.setStudent(studentOpt.get());
            feedback.setFaculty(facultyOpt.get());
            feedback.setCourse(courseOpt.get());
            feedback.setFeedbackResponse(null);

            Feedback saved = feedbackRepository.save(feedback);

            FeedbackResponseDTO responseDTO = new FeedbackResponseDTO();
            responseDTO.setId(saved.getId());
            responseDTO.setRating(saved.getRating());
            responseDTO.setComment(saved.getComment());
            responseDTO.setFacultyName(facultyOpt.get().getName());
            responseDTO.setStudentName(studentOpt.get().getName());
            responseDTO.setCourseName(courseOpt.get().getName());

            return new ResponseModel<>("Feedback submitted successfully", true, responseDTO);

       } 
        catch (Exception e) {
            return new ResponseModel<>("Something went wrong: " + e.getMessage(), false, null);
        }
    }

    //Faculty can see all its feedback submitted by students
    @Override
    public ResponseModel<List<FeedbackViewDTO>> getOwnFeedback(String email) {
        Optional<User> facultyOpt = userRepository.findByEmail(email);

        if (!facultyOpt.map(f->Role.FACULTY.equals(f.getRole())).orElse(false)) {
            return new ResponseModel<>("No faculty found", false, null);
        }
        
        List<Feedback> feedbackList = feedbackRepository.findByFacultyId(facultyOpt.get().getId());
        List<FeedbackViewDTO> feedbackDTOs = feedbackList.stream()
             .map(f -> new FeedbackViewDTO(
               f.getId(),
               f.getStudent().getName(),
               f.getRating(),
               f.getComment()
         ))
        .collect(Collectors.toList());
       
       return new ResponseModel<>("Feedback retrieved successfully", true, feedbackDTOs);
   }


    //Need to do some spring security work here
    @Override
    public ResponseModel<String> respondToFeedback(FeedbackReplyDTO dto, String email, Long studentId) {
       Optional<User> facultyOpt = userRepository.findByEmail(email);
       
       if(!facultyOpt.map(f->Role.FACULTY.equals(f.getRole())).orElse(false)) {
          return new ResponseModel<>("No faculty found", false, null);
        }

       Optional<Feedback> feedbackOpt = feedbackRepository.findByFacultyAndStudentId(facultyOpt.get(),studentId);
       if (feedbackOpt.isEmpty()) {
           return new ResponseModel<>("Feedback not found", false, null);
       }

       Feedback feedback = feedbackOpt.get();


      // To Avoid duplicate responses
       if (feedback.getFeedbackResponse() != null && !feedback.getFeedbackResponse().isEmpty()) {
           return new ResponseModel<>("Feedback already responded", false, null);
       }

       feedback.setFeedbackResponse(dto.getResponse());
       feedbackRepository.save(feedback);

       return new ResponseModel<>("Response added successfully", true, null);

      }

    //As per Requirements only faculty has access for this Api
    @Override
    public ResponseModel<FacultyDashboardDTO> getFacultyDashboard(String email) {
       try {

        Optional<User> facultyOpt = userRepository.findByEmail(email);

        if(facultyOpt ==null || !facultyOpt.map(f->Role.FACULTY.equals(f.getRole())).orElse(false)) {
            return new ResponseModel<>("No faculty found", false, null);
        }
        List<Feedback> feedbackList = feedbackRepository.findByFacultyId(facultyOpt.get().getId());

        if (feedbackList.isEmpty()) {
            return new ResponseModel<>("No feedback available", true, new FacultyDashboardDTO(0, 0.0));
        }

        long totalFeedbacks = feedbackList.size();
        double averageRating = feedbackList.stream()
            .mapToInt(Feedback::getRating)
            .average()
            .orElse(0.0);

        FacultyDashboardDTO dto = new FacultyDashboardDTO(totalFeedbacks, averageRating);
        return new ResponseModel<>("Dashboard fetched successfully", true, dto);

       } 
        catch (Exception e) {
         return new ResponseModel<>("An unexpected error occurred: " + e.getMessage(), false, null);
      }
    }
    
    //To Export Feedback to CSV,  only Admin has access 
    @Override
    public void exportFeedbacksToCSV(HttpServletResponse response)  {
        
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=feedback.csv");

        List<Feedback> feedbackList = feedbackRepository.findAll();

        try (CSVWriter writer = new CSVWriter(new OutputStreamWriter(response.getOutputStream()))) {
            String[] header = {"ID", "Student Name", "Course", "Faculty Name", "Rating", "Comment"};
            writer.writeNext(header);

            for (Feedback feedback : feedbackList) {
                String[] row = {
                    String.valueOf(feedback.getId()),
                    safe(feedback.getStudent().getName()),
                    safe(feedback.getCourse().getName()),
                    safe(feedback.getFaculty().getName()),
                    String.valueOf(feedback.getRating()),
                    safe(feedback.getComment()),
            
                };
                writer.writeNext(row);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String safe(String input) {
        return input == null ? "" : input;
    }

    

}
