package com.acme.customer.controller;

import com.acme.customer.dto.ContactResponse;
import com.acme.customer.dto.CustomerRequest;
import com.acme.customer.dto.CustomerResponse;
import com.acme.customer.dto.LoginRequest;
import com.acme.customer.service.CustomerService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private static final Logger log = LoggerFactory.getLogger(CustomerController.class);

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public CustomerResponse getById(@PathVariable Long id) {
        log.info("GET /api/v1/customers/{}", id);
        return service.getById(id);
    }

    @GetMapping("/{id}/contact")
    public ContactResponse getContact(@PathVariable Long id) {
        log.info("GET /api/v1/customers/{}/contact", id);
        return service.getContactById(id);
    }

    @GetMapping
    public List<CustomerResponse> getAll() {
        log.info("GET /api/v1/customers");
        return service.getAll();
    }

    @GetMapping("/status/{status}")
    public List<CustomerResponse> getByStatus(@PathVariable String status) {
        log.info("GET /api/v1/customers/status/{}", status);
        return service.getByStatus(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse create(@Valid @RequestBody CustomerRequest request) {
        log.info("POST /api/v1/customers");
        return service.create(request);
    }

    @PostMapping("/login")
    public CustomerResponse login(@Valid @RequestBody LoginRequest request) {
        log.info("POST /api/v1/customers/login");
        return service.login(request);
    }

    @PutMapping("/{id}")
    public CustomerResponse update(@PathVariable Long id, @Valid @RequestBody CustomerRequest request) {
        log.info("PUT /api/v1/customers/{}", id);
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("DELETE /api/v1/customers/{}", id);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
