package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.dto.IssueTypeRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueTypeResponse;
import cz.cvut.fel.ear.helpdesk.dto.StatusResponse;
import cz.cvut.fel.ear.helpdesk.service.IssueTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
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

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public IssueTypeResponse getIssueType(@PathVariable Long id) {
        return new IssueTypeResponse(issueTypeService.getIssueType(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Void> createIssueType(@RequestBody IssueTypeRequest issueTypeRequest) {
        LOG.info("Creating issue type");
        // use dto for param instead of entity
        issueTypeService.createIssueType(issueTypeRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateIssueType(@PathVariable Long id, @RequestBody IssueTypeRequest issueTypeRequest) {
        issueTypeService.updateIssueType(id, issueTypeRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteIssueType(@PathVariable Long id) {
        issueTypeService.deleteIssueType(id);
    }


}
