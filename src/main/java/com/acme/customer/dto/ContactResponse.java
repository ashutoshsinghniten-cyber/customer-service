package com.acme.customer.dto;

public record ContactResponse(
        Long id,
        String full_Name,
        String email,
        String phone
) {
}
