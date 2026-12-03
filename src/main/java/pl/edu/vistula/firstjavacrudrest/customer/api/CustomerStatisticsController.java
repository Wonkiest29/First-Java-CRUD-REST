package pl.edu.vistula.firstjavacrudrest.customer.api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.edu.vistula.firstjavacrudrest.customer.api.response.CustomerStatisticsResponse;
import pl.edu.vistula.firstjavacrudrest.customer.repository.CustomerRepository;

@RestController
@RequestMapping("/api/customers")
public class CustomerStatisticsController {

    private static final String CONTRIBUTOR_STUDENT_ID = "71536";

    private final CustomerRepository customerRepository;

    public CustomerStatisticsController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/statistics")
    @Operation(summary = "Customer statistics")
    public ResponseEntity<CustomerStatisticsResponse> statistics() {
        long totalCustomers = customerRepository.count();
        return ResponseEntity.ok(new CustomerStatisticsResponse(totalCustomers, CONTRIBUTOR_STUDENT_ID));
    }
}
