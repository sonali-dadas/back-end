package com.project.trading.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AccountDetailsResponse {

    private String email;

    private String accountNumber;
}