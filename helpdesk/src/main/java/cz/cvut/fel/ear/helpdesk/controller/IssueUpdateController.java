package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.entities.IssueUpdate;
import cz.cvut.fel.ear.helpdesk.service.IssueUpdateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/issueUpdates")
public class IssueUpdateController {
    IssueUpdateService issueUpdateService;

    @Autowired
    public IssueUpdateController(IssueUpdateService issueUpdateService) {
        this.issueUpdateService = issueUpdateService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createIssueUpdate(@RequestBody IssueUpdate issueUpdate) {
        issueUpdateService.createIssueUpdate(issueUpdate);
        return ResponseEntity.ok().build();
    }
}
