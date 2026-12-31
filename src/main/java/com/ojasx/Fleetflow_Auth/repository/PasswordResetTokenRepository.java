package com.ojasx.Fleetflow_Auth.repository;

import com.ojasx.Fleetflow_Auth.entity.PasswordResetTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetTokenEntity, Long> {

    Optional<PasswordResetTokenEntity> findByTokenHash(String tokenHash);

    void deleteAllByUser_Id(Long userId);
}
