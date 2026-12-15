package com.acme.customer.dto;

public record ContactResponse(
        Long id,
        String fullName,
        String email,
        String phone
) {
}
