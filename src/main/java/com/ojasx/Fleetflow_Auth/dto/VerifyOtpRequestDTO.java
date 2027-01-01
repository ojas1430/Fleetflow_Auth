package com.ojasx.Fleetflow_Auth.dto;

import lombok.Data;

@Data
public class VerifyOtpRequestDTO {

    private String email;
    private String otp;
}