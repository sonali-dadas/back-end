package com.project.trading.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "customer_onboarding")
@Data
public class CustomerOnboarding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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