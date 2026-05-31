package com.project.trading.dto;

import lombok.Data;

@Data
public class ForgotUsernameRequest {

    private String lastName;
    private String dob;
    private String email;
    private String phoneNumber;
    private String countryCode;
}
