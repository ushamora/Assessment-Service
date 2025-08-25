package com.wipro.usha.repo;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.usha.entities.Assessment;

public interface AssessmentRepo extends JpaRepository<Assessment, Long> {
    List<Assessment> findByStudentId(Long studentId);
    List<Assessment> findByCourseId(Long courseId);
}
