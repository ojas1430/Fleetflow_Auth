
package com.ojasx.Fleetflow_Auth.controller;

import com.ojasx.Fleetflow_Auth.dto.SendOtpRequestDTO;
import com.ojasx.Fleetflow_Auth.dto.VerifyOtpRequestDTO;
import com.ojasx.Fleetflow_Auth.service.AuthService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class EmailOtpController {

    private final AuthService authService;

    @PostMapping("/send-otp")
    public String sendOtp(@RequestBody SendOtpRequestDTO request) {

        return authService.sendOtp(request);
    }

    @PostMapping("/verify-otp")
    public Map<String, String> verifyOtp(
            @RequestBody VerifyOtpRequestDTO request) {

        String token = authService.verifyOtp(request);

        return Map.of(
                "message", "Email verified successfully",
                "token", token
        );
    }
}
