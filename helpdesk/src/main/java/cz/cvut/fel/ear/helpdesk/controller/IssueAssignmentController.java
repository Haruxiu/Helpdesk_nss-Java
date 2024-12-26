package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.entities.IssueAssignment;
import cz.cvut.fel.ear.helpdesk.service.IssueAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/issueAssignments")
public class IssueAssignmentController {
    private IssueAssignmentService issueAssignmentService;

    @Autowired
    public IssueAssignmentController(IssueAssignmentService issueAssignmentService) {
        this.issueAssignmentService = issueAssignmentService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createIssueAssignment(@RequestBody IssueAssignment issueAssignment) {
        issueAssignmentService.createIssueAssignment(issueAssignment);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteIssueAssignment(@PathVariable Long id) {
        issueAssignmentService.deleteIssueAssignment(id);
    }


}
