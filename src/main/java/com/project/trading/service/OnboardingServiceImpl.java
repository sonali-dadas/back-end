package com.project.trading.service;

import com.project.trading.dto.OnboardingRequestDTO;
import com.project.trading.entity.CustomerOnboarding;
import com.project.trading.repository.CustomerOnboardingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OnboardingServiceImpl
        implements OnboardingService {

    private final CustomerOnboardingRepository repository;
    private final RiskAssessmentService riskService;

    @Override
    public CustomerOnboarding saveOrUpdate(
            OnboardingRequestDTO request,
            String email) {

        CustomerOnboarding onboarding =
                repository.findByEmail(email)
                        .orElse(new CustomerOnboarding());

        onboarding.setEmail(email);

        if (request.getPlatformName() != null) {
            onboarding.setPlatformName(
                    request.getPlatformName());
        }

        if (request.getFirstName() != null) {
            onboarding.setFirstName(
                    request.getFirstName());
        }

        if (request.getMiddleName() != null) {
            onboarding.setMiddleName(
                    request.getMiddleName());
        }

        if (request.getLastName() != null) {
            onboarding.setLastName(
                    request.getLastName());
        }

        if (request.getDateOfBirth() != null) {
            onboarding.setDateOfBirth(
                    request.getDateOfBirth());
        }

        if (request.getResidencyAndCitizenship() != null) {
            onboarding.setResidencyAndCitizenship(
                    request.getResidencyAndCitizenship());
        }

        if (request.getUnitFlat() != null) {
            onboarding.setUnitFlat(
                    request.getUnitFlat());
        }

        if (request.getStreetBuildingNumber() != null) {
            onboarding.setStreetBuildingNumber(
                    request.getStreetBuildingNumber());
        }

        if (request.getStreetName() != null) {
            onboarding.setStreetName(
                    request.getStreetName());
        }

        if (request.getCity() != null) {
            onboarding.setCity(
                    request.getCity());
        }

        if (request.getPostalCode() != null) {
            onboarding.setPostalCode(
                    request.getPostalCode());
        }

        if (request.getPhoneNumber() != null) {
            onboarding.setPhoneNumber(
                    request.getPhoneNumber());
        }

        if (request.getEmploymentStatus() != null) {
            onboarding.setEmploymentStatus(
                    request.getEmploymentStatus());
        }

        if (request.getIndustry() != null) {
            onboarding.setIndustry(
                    request.getIndustry());
        }

        if (request.getRole() != null) {
            onboarding.setRole(
                    request.getRole());
        }

        if (request.getAnnualIncomeBeforeTax() != null) {
            onboarding.setAnnualIncomeBeforeTax(
                    request.getAnnualIncomeBeforeTax());
        }

        if (request.getFriendsAndFamilyReferral() != null) {
            onboarding.setFriendsAndFamilyReferral(
                    request.getFriendsAndFamilyReferral());
        }

        // Generate only once
        if (onboarding.getAccountNumber() == null) {

            onboarding.setAccountNumber(
                    generateAccountNumber()
            );
        }

        return repository.save(onboarding);
    }

    public String generateAccountNumber() {

        Random random = new Random();

        int number = 10000000 + random.nextInt(90000000);

        return "FX" + number;
    }

    @Override
    public CustomerOnboarding getApplication(String email) {

        CustomerOnboarding onboarding =
                repository.findByEmail(email)
                        .orElse(
                                new CustomerOnboarding()
                        );
        return onboarding;
    }
}