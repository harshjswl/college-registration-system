package com.oriental.registration.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegistrationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @Column(unique = true,nullable = false)
    private String enrollment;

    @Column(unique = true, nullable = false)
    private String number;

    @Email
    @Column(unique = true,nullable = false)
    private String collegeEmail;

    private Semester semester;

    private Branch branch;

    private Course course;

    @Column(nullable = false,unique = true)
    private String transactionId;

    @Lob
    private byte[] transactionReceipt;

    private Boolean verified = false;


    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

}
