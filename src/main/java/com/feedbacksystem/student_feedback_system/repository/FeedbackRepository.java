package com.feedbacksystem.student_feedback_system.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.feedbacksystem.student_feedback_system.entity.Feedback;
import com.feedbacksystem.student_feedback_system.entity.User;


@Repository
public interface FeedbackRepository extends JpaRepository<Feedback,Long> {

    List<Feedback> findByFacultyId(Long facultyId);

    Optional<Feedback> findByFaculty(User user);

    Optional<Feedback> findByFacultyAndStudentId(User user, Long studentId);

    Optional<Feedback> findByFacultyIdAndStudentId(Long facultyId, Long studentId);


}
