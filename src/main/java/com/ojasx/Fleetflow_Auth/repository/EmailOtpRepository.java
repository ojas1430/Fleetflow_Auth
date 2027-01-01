package com.ojasx.Fleetflow_Auth.repository;

import com.ojasx.Fleetflow_Auth.entity.EmailOtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmailOtpRepository extends JpaRepository<EmailOtpEntity, Long> {

    Optional<EmailOtpEntity> findTopByEmailOrderByCreatedAtDesc(String email);

    void deleteByEmailAndVerifiedFalse(String email);
}
