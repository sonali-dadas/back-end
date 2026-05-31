package com.project.trading.service;

import com.project.trading.dto.*;
import com.project.trading.entity.User;
import com.project.trading.repository.UserRepository;
import com.project.trading.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final EmailService emailService;

    @Override
    public AuthResponse signup(SignupRequest request) {

        boolean exists = userRepository
                .findByEmail(request.getEmail())
                .isPresent();

        if (exists) {
            throw new RuntimeException(
                    "User already exists"
            );
        }

        User user = User.builder()
                .country(request.getCountry())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .role("USER")
                .build();

        userRepository.save(user);

        String token =
                jwtUtil.generateToken(
                        user.getEmail()
                );

        return new AuthResponse(
                token,
                user.getEmail()
        );
    }


    @Override
    public AuthResponse login(
            LoginRequest request) {

        User user = userRepository
                .findByEmail(
                        request.getEmail()
                )
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        )
                );

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException(
                    "Invalid password"
            );
        }

        String token =
                jwtUtil.generateToken(
                        user.getEmail()
                );

        return new AuthResponse(
                token,
                user.getEmail()
        );
    }

    @Override
    public String forgotPassword(
            ForgotPasswordRequest request
    ) {

        User user =
                userRepository.findByEmail(
                        request.getEmail()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        )
                );

        if (!user.getEmail()
                .equalsIgnoreCase(
                        request.getUsername()
                )) {

            throw new RuntimeException(
                    "Invalid username"
            );
        }

        String token =
                UUID.randomUUID()
                        .toString();

        user.setResetToken(token);

        user.setResetTokenExpiry(
                LocalDateTime.now()
                        .plusMinutes(30)
        );

        userRepository.save(user);

        String resetLink =
                "http://localhost:3000/reset-password?token="
                        + token;

        String emailBody =
                "Click below link to reset password:\n\n"
                        + resetLink
                        + "\n\nThis link expires in 30 minutes.";


        emailService.sendEmail(
                user.getEmail(),
                "Reset Password",
                emailBody
        );

        return "Reset password email sent";
    }

    @Override
    public String forgotUsername(
            ForgotUsernameRequest request) {
        return "Username sent successfully";
    }
}