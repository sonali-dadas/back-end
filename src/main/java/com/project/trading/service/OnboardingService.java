package com.project.trading.service;

import com.project.trading.dto.OnboardingRequestDTO;
import com.project.trading.entity.CustomerOnboarding;

public interface OnboardingService {

    public CustomerOnboarding saveOrUpdate(
            OnboardingRequestDTO request,String email
    );

    CustomerOnboarding getApplication(String email);
}
