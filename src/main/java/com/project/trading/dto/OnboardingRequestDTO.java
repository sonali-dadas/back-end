package com.project.trading.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class OnboardingRequestDTO {

    private Long id;

    private String email;

    private String platformName;

    private String firstName;

    private String middleName;

    private String lastName;

    private String dateOfBirth;

    private String residencyAndCitizenship;

    private String unitFlat;

    private String streetBuildingNumber;

    private String streetName;

    private String city;

    private String postalCode;

    private String phoneNumber;

    private String employmentStatus;

    private String industry;

    private String role;

    private String annualIncomeBeforeTax;

    private String friendsAndFamilyReferral;

    private String accountNumber;
}