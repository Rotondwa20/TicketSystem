
package co.za.portfolio.controller;

import co.za.portfolio.domain.Customer;
import co.za.portfolio.dto.customer.CustomerResponse;
import co.za.portfolio.dto.customer.CreateCustomer;
import co.za.portfolio.dto.customer.UpdateCustomer;
import co.za.portfolio.service.CustomerService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    // CREATE CUSTOMER
    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(
            @RequestBody CreateCustomer request) {

        CustomerResponse response =
                customerService.createCustomer(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // FIND CUSTOMER BY EMAIL
    @GetMapping("/email/{email}")
    public ResponseEntity<Customer> findCustomerByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(
                customerService.findCustomerByEmail(email)
        );
    }

    // UPDATE CUSTOMER
    @PutMapping("/email/{email}")
    public ResponseEntity<CustomerResponse> updateCustomer(
            @PathVariable String email,
            @RequestBody UpdateCustomer request) {

        return ResponseEntity.ok(
                customerService.updateCustomer(email, request)
        );
    }


}
