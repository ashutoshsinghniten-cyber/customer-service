package com.acme.customer.mapper;

import com.acme.customer.domain.Customer;
import com.acme.customer.dto.ContactResponse;
import com.acme.customer.dto.CustomerRequest;
import com.acme.customer.dto.CustomerResponse;
import com.acme.customer.util.PasswordHasher;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer toEntity(CustomerRequest request) {
        Customer customer = new Customer();
        customer.setFullName(request.fullName());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());
        customer.setAddress(request.address());
        customer.setPasswordHash(PasswordHasher.hash(request.password()));
        if (request.status() != null && !request.status().isBlank()) {
            customer.setStatus(request.status());
        }
        return customer;
    }

    public void updateEntity(Customer customer, CustomerRequest request) {
        customer.setFullName(request.fullName());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());
        customer.setAddress(request.address());
        customer.setPasswordHash(PasswordHasher.hash(request.password()));
        if (request.status() != null && !request.status().isBlank()) {
            customer.setStatus(request.status());
        }
    }

    public CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getAddress(),
                customer.getStatus()
        );
    }

    public ContactResponse toContactResponse(Customer customer) {
        return new ContactResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhone()
        );
    }
}
