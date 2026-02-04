package com.leonardo.agenda_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class RegisterRequest {
    @NotBlank
    private String fullName;

    @Email
    private String email;

    @NotBlank
    @Size(min = 8)
    private String password;
}
