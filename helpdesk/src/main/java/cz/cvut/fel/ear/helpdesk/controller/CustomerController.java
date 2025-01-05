package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
    private static final Logger LOG = Logger.getLogger(CustomerController.class.getName());
    private CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping(value = "/{id}/issues", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<GetIssueResponse> getIssuesByCustomer(@PathVariable Long id,
                                                      @RequestParam(value = "resolved", required = false) Boolean resolved,
                                                      @RequestParam(value = "orderBy", defaultValue = "createdAt") String orderBy,
                                                      @RequestParam(value = "order", defaultValue = "asc") String order,
                                                      @RequestParam(value = "page", defaultValue = "0") Integer page
    ) {
        return customerService.getIssuesFromCustomer(id, orderBy, order, page, resolved).stream()
                .map(GetIssueResponse::new)
                .toList();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Customer getCustomer(@PathVariable Long id) {
        return customerService.findCustomerById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createIssue(@RequestBody Customer customer) {
        customerService.createCustomer(customer);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
    }
}
