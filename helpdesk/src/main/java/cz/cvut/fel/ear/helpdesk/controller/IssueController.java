package cz.cvut.fel.ear.helpdesk.controller;

import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.dto.Issue.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueAssignmentRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.dto.modelDto.EmployeeDto;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.User;
import cz.cvut.fel.ear.helpdesk.kafka.KafkaProducer;
import cz.cvut.fel.ear.helpdesk.security.SecurityUtils;
import cz.cvut.fel.ear.helpdesk.service.impl.IssueAssignmentServiceImpl;
import cz.cvut.fel.ear.helpdesk.service.impl.IssueServiceImpl;
import cz.cvut.fel.ear.helpdesk.service.impl.IssueUpdateServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/v1/issues")
@Slf4j
public class IssueController {
    private static Logger LOG = Logger.getLogger(IssueController.class.getName());
    private final IssueServiceImpl issueService;
    private final IssueUpdateServiceImpl issueUpdateService;
    private final IssueAssignmentServiceImpl issueAssignmentService;
    private final KafkaProducer kafkaProducer;

    @Autowired
    public IssueController(IssueServiceImpl issueService, IssueUpdateServiceImpl issueUpdateService, IssueAssignmentServiceImpl issueAssignmentService, KafkaProducer kafkaProducer) {
        this.issueService = issueService;
        this.issueUpdateService = issueUpdateService;
        this.issueAssignmentService = issueAssignmentService;
        this.kafkaProducer = kafkaProducer;
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public GetIssueResponse getIssue(@PathVariable Long id) {
        log.info("Get issue with id: " + id);
        kafkaProducer.sendMessage("INFO", IssueController.class, "Get issue with id: " + id);

        // This will automatically use the cache-aside pattern from service
        return issueService.getIssue(id);
    }

    @GetMapping(value = "/{id}/employees", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<EmployeeDto> getAllEmployeesFromIssue(@PathVariable Long id) {
        return issueService.getEmployeesAssignToIssue(id);
    }

    @GetMapping(value = "/{id}/issueUpdates", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<IssueUpdateResponse> getAllIssueUpdatesFromIssue(@PathVariable Long id) {
        return issueService.getAllIssueUpdatesFromIssue(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<Void> createIssue(@RequestBody CreateIssueRequest request) {
        User user = SecurityUtils.getCurrentUser();
        GetIssueResponse createdIssue = issueService.createIssue(request, user.getId());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdIssue.getId())
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('EMPLOYEE')")
    public void updateIssue(@PathVariable Long id, @RequestBody UpdateIssueRequest request) {
        issueService.updateIssue(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('MANAGER')")
    public void deleteIssue(@PathVariable Long id) {
        issueService.deleteIssue(id, SecurityUtils.getCurrentUser().getId());
    }

    @PostMapping(value = "/{id}/issueAssignments", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('MANAGER')")
    public void createIssueAssignment(@PathVariable Long id, @RequestBody IssueAssignmentRequest request) {
        if (request.getDepartmentId() != null) {
            LOG.info("Creating issue assignment for department");
            issueAssignmentService.createIssueAssignmentForDepartment(id, request, (Employee) SecurityUtils.getCurrentUser());
            return;
        }
        LOG.info("Creating issue assignment for employee");
        issueAssignmentService.createIssueAssignmentForEmployee(id, request, (Employee) SecurityUtils.getCurrentUser());
    }

    @DeleteMapping("/{id}/issueAssignments/{assignmentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('MANAGER')")
    public void deleteIssueAssignment(@PathVariable Long assignmentId) {
        LOG.info("Deleting issue assignment");
        issueAssignmentService.deleteIssueAssignment(assignmentId, (Employee) SecurityUtils.getCurrentUser());
    }

    @PostMapping(value = "/{id}/issueUpdates", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('EMPLOYEE')")
    public void createIssueUpdate(@PathVariable Long id, @RequestBody IssueUpdateRequest request) {
        issueUpdateService.createIssueUpdate(id, request, (Employee) SecurityUtils.getCurrentUser());
    }
}