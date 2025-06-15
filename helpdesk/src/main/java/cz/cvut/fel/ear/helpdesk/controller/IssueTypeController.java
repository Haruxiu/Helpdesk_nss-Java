package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.dto.IssueTypeRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueTypeResponse;
import cz.cvut.fel.ear.helpdesk.service.impl.IssueTypeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.logging.Logger;


/**
 * Controller that handles HTTP requests for issue type management.
 * It provides endpoints for performing CRUD operations on issue types.
 */
@RestController
@RequestMapping("/api/v1/issueTypes")
public class IssueTypeController {
    private static Logger LOG = Logger.getLogger(IssueController.class.getName());
    private IssueTypeServiceImpl issueTypeService;

    @Autowired
    public IssueTypeController(IssueTypeServiceImpl issueTypeService) {
        this.issueTypeService = issueTypeService;
    }

    /**
     * Retrieves an issue type by its ID.
     *
     * @param id the ID of the issue type to retrieve
     * @return an IssueTypeResponse containing the details of the specified issue type
     */
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public IssueTypeResponse getIssueType(@PathVariable Long id) {
        return issueTypeService.getIssueType(id);
    }

    /**
     * Creates a new issue type.
     *
     * @param issueTypeRequest the details of the issue type to be created, encapsulated in an IssueTypeRequest object
     * @return a response entity with a CREATED (201) HTTP status and no content
     */
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Void> createIssueType(@RequestBody IssueTypeRequest issueTypeRequest) {
        LOG.info("Creating issue type");
        // use dto for param instead of entity
        issueTypeService.createIssueType(issueTypeRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * Updates an existing issue type identified by its ID with the provided details.
     *
     * @param id               the unique identifier of the issue type to be updated
     * @param issueTypeRequest the details of the issue type to update, encapsulated in an IssueTypeRequest object
     */
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateIssueType(@PathVariable Long id, @RequestBody IssueTypeRequest issueTypeRequest) {
        issueTypeService.updateIssueType(id, issueTypeRequest);
    }

    /**
     * Deletes an issue type specified by its ID. If the issue type is currently
     * associated with existing issues, the operation will fail.
     *
     * @param id the ID of the issue type to be deleted
     */
    @DeleteMapping("/{id}")
    public void deleteIssueType(@PathVariable Long id) {
        issueTypeService.deleteIssueType(id);
    }


}
