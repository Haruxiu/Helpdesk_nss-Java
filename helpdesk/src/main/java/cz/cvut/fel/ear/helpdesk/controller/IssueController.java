package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.dto.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueAssignmentRequest;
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
    private final IssueService issueService;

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
    // todo need authorized user
    public ResponseEntity<Void> createIssue(@RequestBody CreateIssueRequest request) {
        User user = SecurityUtils.getCurrentUser();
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
    // todo need authorized user
    public void deleteIssue(@PathVariable Long id) {
        issueService.deleteIssue(id);
    }

    @PostMapping(value = "/{id}/issueAssignments", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    //todo need authorized user
    public void createIssueAssignment(@PathVariable Long id, @RequestBody IssueAssignmentRequest request) {
        if (request.getDepartmentId() != null) {
            issueService.createIssueAssignmentForDepartment(id, request, (Employee) SecurityUtils.getCurrentUser());
            return;
        }
        issueService.createIssueAssignmentForEmployee(id, request, (Employee) SecurityUtils.getCurrentUser());
    }

    @DeleteMapping("/{id}/issueAssignments/{assignmentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    //todo need authorized user
    public void deleteIssueAssignment(@PathVariable Long assignmentId) {
        issueService.deleteIssueAssignment(assignmentId, (Employee) SecurityUtils.getCurrentUser());
    }
}
