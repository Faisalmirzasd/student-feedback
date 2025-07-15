package com.feedbacksystem.student_feedback_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.feedbacksystem.student_feedback_system.entity.Course;

@Repository
public interface CourseRepository extends JpaRepository <Course,Long> {

    boolean existsByName(String name);

}
