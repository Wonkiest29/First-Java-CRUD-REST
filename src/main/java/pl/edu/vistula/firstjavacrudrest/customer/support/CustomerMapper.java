package pl.edu.vistula.firstjavacrudrest.customer.support;

import org.springframework.stereotype.Component;
import pl.edu.vistula.firstjavacrudrest.customer.api.request.CustomerRequest;
import pl.edu.vistula.firstjavacrudrest.customer.api.response.CustomerResponse;
import pl.edu.vistula.firstjavacrudrest.customer.domain.Customer;

@Component
public class CustomerMapper {

    public Customer toCustomer(CustomerRequest request) {
        return new Customer(request.firstName().trim(), request.lastName().trim(), request.email().trim());
    }

    public void updateCustomer(Customer customer, CustomerRequest request) {
        customer.setFirstName(request.firstName().trim());
        customer.setLastName(request.lastName().trim());
        customer.setEmail(request.email().trim());
    }

    public CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getFirstName(), customer.getLastName(), customer.getEmail());
    }
}
