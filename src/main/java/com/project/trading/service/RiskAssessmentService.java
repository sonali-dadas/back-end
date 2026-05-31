package com.project.trading.service;

import com.project.trading.dto.OnboardingRequestDTO;
import org.springframework.stereotype.Service;

@Service
public class RiskAssessmentService {

    public boolean isEligible(OnboardingRequestDTO dto) {

//        if (dto.getPanNumber() == null ||
//                dto.getPanNumber().isBlank()) {
//            return false;
//        }
//
//        if (dto.getAnnualIncome() == null ||
//                dto.getAnnualIncome() < 200000) {
//            return false;
//        }

        return true;
    }
}