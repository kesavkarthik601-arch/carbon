
package com.carboncredit.carbonplatform.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.carboncredit.carbonplatform.dto.ResetPasswordRequest;
import com.carboncredit.carbonplatform.service.PasswordResetService;

@RestController
@RequestMapping("/api/password")
public class PasswordResetController {

    private final PasswordResetService passwordResetService;

    public PasswordResetController(
            PasswordResetService passwordResetService) {

        this.passwordResetService = passwordResetService;
    }

    // Forgot Password - Send OTP
    @PostMapping("/forgot")
    public Map<String, String> forgotPassword(
            @RequestBody Map<String, String> request) {

        String email = request.get("email");

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        passwordResetService.sendPasswordResetOtp(email);

        return Map.of(
                "message",
                "If the account exists, an OTP has been sent to the registered email."
        );
    }

    // Verify OTP and Reset Password
    @PostMapping("/reset")
    public Map<String, String> resetPassword(
            @RequestBody ResetPasswordRequest request) {

        String result = passwordResetService.resetPassword(request);

        return Map.of("message", result);
    }
}
