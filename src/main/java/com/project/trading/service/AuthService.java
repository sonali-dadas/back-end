package com.project.trading.service;

import com.project.trading.dto.*;

public interface AuthService {

    AuthResponse  signup(SignupRequest request);

    AuthResponse login(LoginRequest request);


    public String forgotPassword(
            ForgotPasswordRequest request);

    public String forgotUsername(
            ForgotUsernameRequest request) ;
}
