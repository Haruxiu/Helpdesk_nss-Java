package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.service.EmployeeService;
import cz.cvut.fel.ear.helpdesk.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;


@RequestMapping("/api/v1/employees")
@RestController
public class EmployeeController {
    private static final Logger logger = Logger.getLogger(EmployeeController.class.getName());
    private EmployeeService employeeService;
    private IssueService issueService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * Get issues from employees id
     *
     * @param id       employee id
     * @param resolved if issue is resolved
     * @param orderBy  order by issue criteria
     * @param order    order asc or desc
     * @param page     page number
     * @return list of issues response
     */
    @GetMapping(value = "/{id}/issues", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<GetIssueResponse> getIssuesByEmployee(@PathVariable Long id,
                                                      @RequestParam(value = "resolved", required = false) Boolean resolved,
                                                      @RequestParam(value = "orderBy", defaultValue = "createdDate") String orderBy,
                                                      @RequestParam(value = "order", defaultValue = "asc") String order,
                                                      @RequestParam(value = "page", defaultValue = "0") Integer page
    ) {
        return employeeService.getIssuesFromEmployee(id, orderBy, order, page, resolved).stream()
                .map(GetIssueResponse::new)
                .toList();
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Employee createEmployee(@RequestBody Employee employee) {
        employeeService.createEmployee(employee);
        return employee;
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployee(@RequestParam Long id) {
        employeeService.deleteEmployee(id);
    }


}
