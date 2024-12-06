package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/rest/customers")
public class CustomerController {
    private static final Logger LOG = Logger.getLogger(CustomerController.class.getName());
    private CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping(value = "/{id}/issues", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Issue> getIssuesByCustomer(@PathVariable Long id,
                                           @RequestParam(value = "status", required = false) String status,
                                           @RequestParam(value = "orderBy", defaultValue = "createdDate") String orderBy,
                                           @RequestParam(value = "order", defaultValue = "asc") String order
    ){
        if(status != null){
            return customerService.getAllIssuesFromCustomer(id);
        }
        return customerService.getIssuesFromCustomerByStatus(id, status);
    }
}
