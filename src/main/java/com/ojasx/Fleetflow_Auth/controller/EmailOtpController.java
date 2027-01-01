
package com.ojasx.Fleetflow_Auth.controller;

import com.ojasx.Fleetflow_Auth.dto.SendOtpRequestDTO;
import com.ojasx.Fleetflow_Auth.dto.VerifyOtpRequestDTO;
import com.ojasx.Fleetflow_Auth.service.EmailOtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class EmailOtpController {

    private final EmailOtpService emailOtpService;

    @PostMapping("/send-otp")
    public String sendOtp(@RequestBody SendOtpRequestDTO request) {
        return emailOtpService.sendOtp(request);
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestBody VerifyOtpRequestDTO request) {
        return emailOtpService.verifyOtp(request);
    }
}
