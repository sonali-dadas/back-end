package com.project.trading.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupRequest {

    private String country;
    private String email;
    private String password;
}