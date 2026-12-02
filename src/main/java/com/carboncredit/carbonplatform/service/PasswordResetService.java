
package com.carboncredit.carbonplatform.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.carboncredit.carbonplatform.dto.ResetPasswordRequest;
import com.carboncredit.carbonplatform.entity.PasswordResetOtp;
import com.carboncredit.carbonplatform.entity.User;
import com.carboncredit.carbonplatform.repository.PasswordResetOtpRepository;
import com.carboncredit.carbonplatform.repository.UserRepository;

@Service
public class PasswordResetService {

    private final PasswordResetOtpRepository otpRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    private final SecureRandom random = new SecureRandom();

    public PasswordResetService(
            PasswordResetOtpRepository otpRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            EmailService emailService) {

        this.otpRepository = otpRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    // Generate and send OTP
    @Transactional
    public void sendPasswordResetOtp(String email) {

        if (!userRepository.existsByEmail(email)) {
            return;
        }

        // Generate 6-digit OTP
        String otp = String.valueOf(
                random.nextInt(100000, 1000000)
        );

        // Delete previous OTP
        otpRepository.deleteByEmail(email);

        // Create new OTP
        PasswordResetOtp resetOtp = new PasswordResetOtp();

        resetOtp.setEmail(email);
        resetOtp.setOtp(passwordEncoder.encode(otp));

        // OTP expires in 5 minutes
        resetOtp.setExpiryTime(
                LocalDateTime.now().plusMinutes(5)
        );

        otpRepository.save(resetOtp);

        // Send OTP email
        emailService.sendOtpEmail(email, otp);
    }

    // Verify OTP and reset password
    @Transactional
    public String resetPassword(ResetPasswordRequest request) {

        String email = request.getEmail();
        String otp = request.getOtp();
        String newPassword = request.getNewPassword();

        if (email == null || email.isBlank()
                || otp == null || otp.isBlank()
                || newPassword == null || newPassword.isBlank()) {

            throw new IllegalArgumentException(
                    "Email, OTP and new password are required"
            );
        }

        if (newPassword.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters"
            );
        }

        // Find OTP
        PasswordResetOtp resetOtp = otpRepository
                .findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException(
                        "OTP not found. Please request a new OTP"
                ));

        // Check OTP expiry
        if (LocalDateTime.now().isAfter(resetOtp.getExpiryTime())) {

            otpRepository.deleteByEmail(email);

            throw new IllegalArgumentException(
                    "OTP expired. Please request a new OTP"
            );
        }

        // Verify OTP
        if (!passwordEncoder.matches(otp, resetOtp.getOtp())) {
            throw new IllegalArgumentException("Invalid OTP");
        }

        // Find user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException(
                        "User not found"
                ));

        // Encrypt new password
        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        userRepository.save(user);

        // Delete OTP after successful reset
        otpRepository.deleteByEmail(email);

        return "Password reset successfully";
    }
}
