package com.acme.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// public record CustomerRequest(
//         @NotBlank @Size(max = 150) String fullName,
//         @NotBlank @Email @Size(max = 180) String email,
//         @Size(max = 40) String phone,
//         @Size(max = 255) String address,
//         String status
// ) {
// public record CustomerRequest(
//         @NotBlank @Size(max = 150) String fullName,
//         @NotBlank @Email @Size(max = 180) String email,
//         @Size(max = 40) String phone,
//         @Size(max = 255) String address,
//         String status
// ) {
