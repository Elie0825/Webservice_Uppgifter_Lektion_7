package com.david.WebService_Uppgifter_Lektion_7.dto;


import jakarta.validation.constraints.NotNull;

public record StudentRequest(

        @NotNull(message = "You must fill in your name") String firstName,
        @NotNull (message = "You must fill in your password") String lastName,
        @NotNull (message = "You must fill in your email")  String email
) {}
