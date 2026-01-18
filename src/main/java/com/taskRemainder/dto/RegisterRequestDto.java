package com.taskRemainder.dto;

import jakarta.validation.constraints.*;

public class RegisterRequestDto {

    @NotBlank(message = "Username cannot be blank")
    private String name;
    @Email(message = "Invalid email format")
    @NotNull(message = "Email is required")
    private String email;
    @Size(min = 8, max = 20, message = "Password must be 8–20 characters")
    private String password;
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$",
            message = "Phone number must be exactly 10 digits")
    private String phone;

    public RegisterRequestDto() {
    }

    public RegisterRequestDto(String name, String email, String password, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phoneNumber;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
