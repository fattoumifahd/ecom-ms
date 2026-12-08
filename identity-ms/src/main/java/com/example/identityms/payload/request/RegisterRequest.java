package com.example.identityms.payload.request;

import com.example.identityms.validation.StrongPassword;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class RegisterRequest {
    @NotBlank
    @JsonProperty("first_name")
    private String firstName;
    @JsonProperty("last_name")
    @NotBlank
    private String lastName;
    @NotBlank
    private String email;
    @NotBlank
    @StrongPassword
    private String password;
    @NotBlank
    @JsonProperty("phone_number")
    private String phoneNumber;
}
