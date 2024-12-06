package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.controller.utils.RestUtils;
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
                                           @RequestParam(value = "order", defaultValue = "asc") String order
    ){
        if(status != null){
            return employeeService.getAllIssuesFromEmployee(id);
        }
        return employeeService.getIssuesFromEmployeeByStatus(id, status);
    }
    @PostMapping(value = "/{id}/issues", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createIssue(@PathVariable Long id, @RequestBody Issue issue){
        issueService.createIssue(issue);
        logger.info("Created issue {}");
        final HttpHeaders headers = RestUtils.createLocationHeaderFromCurrentUri("/{id}", issue.getId());
        return new ResponseEntity(headers, HttpStatus.CREATED);
    }
    @DeleteMapping(value = "/{id}/issues/{issueId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteIssue(@PathVariable Long id, @PathVariable Long issueId){
        issueService.deleteIssue(issueId);
        logger.log(Level.INFO, "Deleted issue with id: {0}", issueId);
    }
    @GetMapping(value = "/{id}/issuesAssigment", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Issue> getIssueAssignment(@PathVariable Long id, @RequestParam){
        return employeeService.getIssuesAssignmentByEmployee(id);
    }


}
