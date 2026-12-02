package co.za.portfolio.service;

import co.za.portfolio.domain.Customer;
import co.za.portfolio.dto.customer.CustomerResponse;
import co.za.portfolio.dto.customer.CreateCustomer;
import co.za.portfolio.dto.customer.UpdateCustomer;
import co.za.portfolio.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;


@Service
@Transactional
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public Customer findCustomerByEmail(String email) {

        return customerRepository.findByEmail(email.trim())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Customer not found with email: " + email
                        )
                );
    }


    public CustomerResponse createCustomer(CreateCustomer request) {

        //check if customer with the same email already exists
        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Customer with email " + request.getEmail() + " already exists");
        }
        Customer customer = new Customer();
        customer.setEmail(request.getEmail());
        customer.setName(request.getName());
        customer.setPhoneNumber(request.getPhoneNumber());

        Customer savedCustomer = customerRepository.save(customer);
        return new CustomerResponse(
                savedCustomer.getName(),
                savedCustomer.getEmail(),
                savedCustomer.getPhoneNumber()
        );
    }

    public CustomerResponse updateCustomer(String email, UpdateCustomer request) {
        return null;
    }

    public Customer getCustomerById(UUID customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }
}
