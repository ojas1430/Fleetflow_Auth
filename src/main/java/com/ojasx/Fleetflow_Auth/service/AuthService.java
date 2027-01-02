package com.ojasx.Fleetflow_Auth.service;

import com.ojasx.Fleetflow_Auth.dto.SendOtpRequestDTO;
import com.ojasx.Fleetflow_Auth.dto.VerifyOtpRequestDTO;
import com.ojasx.Fleetflow_Auth.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final EmailOtpService emailOtpService;
    private final JwtService jwtService;

    // Send OTP
    public String sendOtp(SendOtpRequestDTO request) {
        return emailOtpService.sendOtp(request);
    }

    // Verify OTP and generate JWT
    public String verifyOtp(VerifyOtpRequestDTO request) {
        boolean verified = emailOtpService.verifyOtp(request);
        if (!verified) {
            throw new RuntimeException("Invalid OTP");
        }
        String email = request.getEmail();
        // Generate JWT after successful OTP verification
        return jwtService.generateToken(email);
    }
}
