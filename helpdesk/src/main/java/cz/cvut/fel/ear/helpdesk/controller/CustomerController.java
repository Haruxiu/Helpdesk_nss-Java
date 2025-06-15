package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.dto.modelDto.CustomerDto;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.service.impl.CustomerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
    private CustomerServiceImpl customerService;

    @Autowired
    public CustomerController(CustomerServiceImpl customerService) {
        this.customerService = customerService;
    }

    /**
     * Get issues by customer
     *
     * @param id       specific customer id
     * @param resolved return only resolved issues
     * @param orderBy  order by issue field
     * @param order    asc or desc
     * @param page     page number
     * @return list of issues response
     */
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

    /**
     * Get customer by id
     *
     * @param id specific customer id
     * @return customer
     */
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CustomerDto getCustomer(@PathVariable Long id) {
        return customerService.findCustomerById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createCustomer(@RequestBody Customer customer) {
        customerService.createCustomer(customer);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
    }
}
