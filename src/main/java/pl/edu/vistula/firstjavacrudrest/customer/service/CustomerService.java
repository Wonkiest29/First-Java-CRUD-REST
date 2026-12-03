package pl.edu.vistula.firstjavacrudrest.customer.service;

import org.springframework.stereotype.Service;
import pl.edu.vistula.firstjavacrudrest.customer.api.request.CustomerRequest;
import pl.edu.vistula.firstjavacrudrest.customer.api.response.CustomerResponse;
import pl.edu.vistula.firstjavacrudrest.customer.domain.Customer;
import pl.edu.vistula.firstjavacrudrest.customer.repository.CustomerRepository;
import pl.edu.vistula.firstjavacrudrest.customer.support.CustomerMapper;
import pl.edu.vistula.firstjavacrudrest.customer.support.exception.CustomerNotFoundException;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public CustomerService(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    public List<CustomerResponse> findAll(String name) {
        List<Customer> customers;
        if (name == null || name.isBlank()) {
            customers = customerRepository.findAll();
        } else {
            String value = name.trim();
            customers = customerRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(value, value);
        }
        return customers.stream().map(customerMapper::toResponse).toList();
    }

    public CustomerResponse find(Long id) {
        return customerMapper.toResponse(getCustomer(id));
    }

    public CustomerResponse create(CustomerRequest request) {
        Customer saved = customerRepository.save(customerMapper.toCustomer(request));
        return customerMapper.toResponse(saved);
    }

    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer = getCustomer(id);
        customerMapper.updateCustomer(customer, request);
        return customerMapper.toResponse(customerRepository.save(customer));
    }

    public void delete(Long id) {
        Customer customer = getCustomer(id);
        customerRepository.delete(customer);
    }

    private Customer getCustomer(Long id) {
        return customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
    }
}
