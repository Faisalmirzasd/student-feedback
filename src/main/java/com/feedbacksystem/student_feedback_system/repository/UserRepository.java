package com.feedbacksystem.student_feedback_system.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.feedbacksystem.student_feedback_system.Utils.Role;
import com.feedbacksystem.student_feedback_system.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long>{

    List<User> findByRoleAndCourseId(Role faculty, Long courseId);

    boolean existsByEmail(String lowerCase);

    Optional<User> findByEmail(String email);

}
