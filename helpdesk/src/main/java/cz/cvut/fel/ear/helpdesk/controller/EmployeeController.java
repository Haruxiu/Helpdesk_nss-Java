package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.controller.utils.RestUtils;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.service.EmployeeService;
import cz.cvut.fel.ear.helpdesk.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


@RequestMapping("/rest/employees")
@RestController
public class EmployeeController {
    private static final Logger logger = Logger.getLogger(EmployeeController.class.getName());
    private EmployeeService employeeService;
    private IssueService issueService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(value = "/{id}/issues", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Issue> getIssuesByEmployee(@PathVariable Long id,
                                           @RequestParam(value = "status", required = false) String status,
                                           @RequestParam(value = "orderBy", defaultValue = "createdDate") String orderBy,
                                           @RequestParam(value = "order", defaultValue = "asc") String order,
                                           @RequestParam(value = "page", defaultValue = "0") Integer page
    ){
        if(status != null){
            return employeeService.getIssuesFromEmployeeByStatus(id, status, orderBy, order, page);
        }
        return employeeService.getIssuesFromEmployee(id, orderBy, order, page);
    }
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Employee createEmployee(@RequestBody Employee employee){
        employeeService.createEmployee(employee);
        return employee;
    }
    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployee(@RequestParam Long id){
        employeeService.deleteEmployee(id);
    }


}
