package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueAssignment;
import cz.cvut.fel.ear.helpdesk.service.IssueAssignmentService;
import cz.cvut.fel.ear.helpdesk.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/issues")
public class IssueController {
    private static Logger LOG = Logger.getLogger(IssueController.class.getName());
    private IssueService issueService;

    @Autowired
    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @GetMapping("/{id}")
    public Issue getIssue(@PathVariable Long id){
        return issueService.getIssue(id);
    }

    @GetMapping("/{id}/issueAssignments")
    public List<IssueAssignment> getAllIssueAssignmentsFromIssue(@PathVariable Long id){
        return issueService.getAllIssueAssignmentsFromIssue(id);
    }
    @GetMapping("/{id}/issueUpdates")
    public List<IssueAssignment> getAllIssueUpdatesFromIssue(@PathVariable Long id){
        return issueService.getAllIssueUpdatesFromIssue(id);
    }
    @PostMapping(consumes = "application/json")
    public ResponseEntity<Void> createIssue(@RequestBody Issue issue){
        issueService.createIssue(issue);
        return ResponseEntity.ok().build();
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateIssue(@PathVariable Long id, @RequestBody Issue issue){
        if(issue.getId().equals(id)){
            throw new IllegalArgumentException("Id in path and in request body do not match");
        }
        issueService.updateIssue(issue);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteIssue(@PathVariable Long id){
        issueService.deleteIssue(id);
    }




}
