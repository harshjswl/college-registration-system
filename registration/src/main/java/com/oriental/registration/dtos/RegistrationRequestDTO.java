package com.oriental.registration.dtos;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegistrationRequestDTO {


    @NotBlank
    private String firstName;


    @NotBlank
    private String lastName;

    @NotBlank
    private String enrollment;

}
