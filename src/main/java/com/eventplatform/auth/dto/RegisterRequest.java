package com.eventplatform.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Schema(description = "Request body for registering a new user")
public class RegisterRequest {

    @Schema(description = "User's email address", example = "alice@example.com")
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @Schema(description = "User's full name", example = "Alice Smith")
    @NotBlank(message = "Full name is required")
    private String fullName;

    @Schema(description = "Password (min 8 chars, at least one digit)", example = "secret123")
    @NotBlank(message = "Password is required")
    @Pattern(regexp = "^(?=.*\\d).{8,}$", message = "Password must be at least 8 characters with at least one digit")
    private String password;

    @Schema(description = "User role", example = "BUYER", allowableValues = {"BUYER", "ORGANISER"})
    @NotBlank(message = "Role is required")
    private String role;

    public RegisterRequest() {
    }

    public RegisterRequest(String email, String fullName, String password, String role) {
        this.email = email;
        this.fullName = fullName;
        this.password = password;
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
