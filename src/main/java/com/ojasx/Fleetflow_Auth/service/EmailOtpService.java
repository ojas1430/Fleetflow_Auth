package com.ojasx.Fleetflow_Auth.service;

import com.ojasx.Fleetflow_Auth.dto.SendOtpRequestDTO;
import com.ojasx.Fleetflow_Auth.dto.VerifyOtpRequestDTO;
import com.ojasx.Fleetflow_Auth.entity.EmailOtpEntity;
import com.ojasx.Fleetflow_Auth.repository.EmailOtpRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EmailOtpService {

    private final EmailOtpRepository emailOtpRepository;
    private final JavaMailSender mailSender;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    private final SecureRandom random = new SecureRandom();

    @Transactional
    public String sendOtp(SendOtpRequestDTO request) {

        String email = request.getEmail();

        // Delete previous unverified OTPs
        emailOtpRepository.deleteByEmailAndVerifiedFalse(email);

        // Generate 6-digit OTP
        String otp = String.format("%06d",
                random.nextInt(1_000_000));

        // Store hashed OTP
        EmailOtpEntity entity = EmailOtpEntity.builder()
                .email(email)
                .otpHash(passwordEncoder.encode(otp))
                .expiresAt(LocalDateTime.now().plusMinutes(5))
                .verified(false)
                .attempts(0)
                .createdAt(LocalDateTime.now())
                .build();

        emailOtpRepository.save(entity);

        // Send email
        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);
        message.setSubject("FleetFlow Email Verification");
        message.setText(
                "Your FleetFlow verification OTP is: " + otp +
                        "\n\nThis OTP expires in 5 minutes."
        );

        mailSender.send(message);

        return "OTP sent successfully";
    }

    @Transactional
    public boolean verifyOtp(VerifyOtpRequestDTO request) {

        EmailOtpEntity entity = emailOtpRepository
                .findTopByEmailOrderByCreatedAtDesc(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("OTP not found"));

        if (entity.isVerified()) {
            throw new RuntimeException("OTP already used");
        }

        if (entity.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        if (entity.getAttempts() >= 5) {
            throw new RuntimeException("Maximum OTP attempts exceeded");
        }

        entity.setAttempts(entity.getAttempts() + 1);

        if (!passwordEncoder.matches(
                request.getOtp(),
                entity.getOtpHash())) {

            emailOtpRepository.save(entity);
            return false;
        }

        entity.setVerified(true);
        emailOtpRepository.save(entity);

        return true;
    }
}