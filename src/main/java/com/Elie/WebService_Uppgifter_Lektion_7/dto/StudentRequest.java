package com.elie.webservice_Uppgifter_Lektion_7.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record StudentRequest(
        @NotBlank(message = "You must fill in your first name") String firstName,
        @NotBlank(message = "You must fill in your last name") String lastName,
        @Email(message = "Email must be valid") @NotBlank(message = "You must fill in your email") String email
) {}
