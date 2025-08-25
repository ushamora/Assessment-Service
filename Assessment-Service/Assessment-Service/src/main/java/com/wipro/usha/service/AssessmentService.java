package com.wipro.usha.service;

import java.util.List;

import com.wipro.usha.dto.AssessmentResponseDTO;
import com.wipro.usha.entities.Assessment;

public interface AssessmentService {
    Assessment addAssessment(Assessment assessment);
    List<Assessment> getAllAssessments();
    AssessmentResponseDTO getAssessmentDetails(Long id);
    void deleteAssessment(Long id);
}
