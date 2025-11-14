
package com.oriental.registration.repository;

import com.oriental.registration.model.RegistrationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface RegistrationRepository extends JpaRepository<RegistrationEntity, UUID> {

    Optional<RegistrationEntity> findByCollegeEmail(String collegeEmail);

    Optional<RegistrationEntity> findByNumber(String number);

    Optional<RegistrationEntity> findByEnrollment(String enrollment);
}
