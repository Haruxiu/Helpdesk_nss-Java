package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.dto.IssueTypeRequest;
import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import cz.cvut.fel.ear.helpdesk.service.IssueTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.logging.Logger;

@RestController
@RequestMapping("/api/v1/issueTypes")
public class IssueTypeController {
    private static Logger LOG = Logger.getLogger(IssueController.class.getName());
    private IssueTypeService issueTypeService;


    @Autowired
    public IssueTypeController(IssueTypeService issueTypeService) {
        this.issueTypeService = issueTypeService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<IssueType> createIssueType(@RequestBody IssueTypeRequest issueTypeRequest) {
        // use dto for param instead of entity
        IssueType issueType = issueTypeService.createIssueType(issueTypeRequest);
        return ResponseEntity.ok(issueType);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<IssueType> updateIssueType(@PathVariable Long id, @RequestBody IssueTypeRequest issueTypeRequest) {
        IssueType issueType = issueTypeService.updateIssueType(id, issueTypeRequest);
        return ResponseEntity.ok(issueType);
    }

    @DeleteMapping("/{id}")
    public void deleteIssueType(@PathVariable Long id) {
        issueTypeService.deleteIssueType(id);
    }


}
