package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.dto.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueUpdate;
import cz.cvut.fel.ear.helpdesk.entities.User;
import cz.cvut.fel.ear.helpdesk.security.SecurityUtils;
import cz.cvut.fel.ear.helpdesk.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/v1/issues")
public class IssueController {
    private static Logger LOG = Logger.getLogger(IssueController.class.getName());
    private IssueService issueService;

    @Autowired
    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Issue getIssue(@PathVariable Long id) {
        return issueService.getIssue(id);
    }

    @GetMapping(value = "/{id}/employeeAssignTo", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Employee> getAllIssueAssignmentsFromIssue(@PathVariable Long id) {
        return issueService.getEmployeesAssignToIssue(id);
    }

    @GetMapping(value = "/{id}/issueUpdates", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<IssueUpdate> getAllIssueUpdatesFromIssue(@PathVariable Long id) {
        return issueService.getAllIssueUpdatesFromIssue(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<String> createIssue(@RequestBody CreateIssueRequest request) {
        User user = SecurityUtils.getCurrentUser();
        if (user == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: Logged in to create an issue");
        }
        if (user instanceof Employee) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: Employee cannot create an issue");
        }
        issueService.createIssue(request, user.getId());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateIssue(@PathVariable Long id, @RequestBody UpdateIssueRequest request) {
        issueService.updateIssue(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteIssue(@PathVariable Long id) {
        issueService.deleteIssue(id);
    }
}
