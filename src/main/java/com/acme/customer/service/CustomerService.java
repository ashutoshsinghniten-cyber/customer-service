package com.acme.customer.service;

import com.acme.customer.domain.Customer;
import com.acme.customer.dto.ContactResponse;
import com.acme.customer.dto.CustomerRequest;
import com.acme.customer.dto.CustomerResponse;
import com.acme.customer.dto.LoginRequest;
import com.acme.customer.exception.DuplicateResourceException;
import com.acme.customer.exception.InvalidCredentialsException;
import com.acme.customer.exception.ResourceNotFoundException;
import com.acme.customer.mapper.CustomerMapper;
import com.acme.customer.repository.CustomerRepository;
import com.acme.customer.util.PasswordHasher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {

    private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public CustomerService(CustomerRepository repository, CustomerMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public CustomerResponse getById(Long id) {
        log.debug("Fetching customer id={}", id);
        Customer customer = findOrThrow(id);
        return mapper.toResponse(customer);
    }

    @Transactional(readOnly = true)
    public ContactResponse getContactById(Long id) {
        log.debug("Fetching contact for customer id={}", id);
        Customer customer = findOrThrow(id);
        return mapper.toContactResponse(customer);
    }

    @Transactional(readOnly = true)
    public List<CustomerResponse> getAll() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<CustomerResponse> getByStatus(String status) {
        return repository.findByStatus(status).stream().map(mapper::toResponse).toList();
    }

    @Transactional
    public CustomerResponse create(CustomerRequest request) {
        log.info("Creating customer with email={}", request.email());
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Customer already exists with email: " + request.email());
        }
        Customer saved = repository.save(mapper.toEntity(request));
        log.info("Created customer id={}", saved.getId());
        return mapper.toResponse(saved);
    }

    @Transactional
    public CustomerResponse update(Long id, CustomerRequest request) {
        log.info("Updating customer id={}", id);
        Customer customer = findOrThrow(id);
        if (!customer.getEmail().equalsIgnoreCase(request.email())
                && repository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Customer already exists with email: " + request.email());
        }
        mapper.updateEntity(customer, request);
        return mapper.toResponse(repository.save(customer));
    }

    @Transactional(readOnly = true)
    public CustomerResponse login(LoginRequest request) {
        log.info("Login attempt for email={}", request.email());
        Customer customer = repository.findByEmail(request.email())
                .filter(c -> PasswordHasher.matches(request.password(), c.getPasswordHash()))
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));
        return mapper.toResponse(customer);
    }

    @Transactional
    public void delete(Long id) {
        log.info("Deleting customer id={}", id);
        Customer customer = findOrThrow(id);
        repository.delete(customer);
    }

    private Customer findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }
}
