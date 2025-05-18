package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueUpdateDao;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateRequest;
import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import jakarta.transaction.Transactional;

public class CreateIssueUpdateEntityFilter implements Filter<IssueUpdateRequest, IssueUpdate> {

    private final IssueDao issueDao;
    private final IssueUpdateDao issueUpdateDao;
    private final Long issueId;
    private final Employee author;

    public CreateIssueUpdateEntityFilter(IssueDao issueDao, IssueUpdateDao issueUpdateDao,
                                         Long issueId, Employee author) {
        this.issueDao = issueDao;
        this.issueUpdateDao = issueUpdateDao;
        this.issueId = issueId;
        this.author = author;
    }

    @Override
    @Transactional
    public IssueUpdate execute(IssueUpdateRequest input) {
        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        IssueAssignment assignment = issueDao.findIssueAssignmentByIssueAndEmployee(issueId, author.getId())
                .orElseThrow(() -> new NotFoundException("Issue " + issueId + " is not assigned to employee " + author.getId()));

        Status status = issueDao.findStatusFromIssue(issueId, input.getStatusId())
                .orElseThrow(() -> new NotFoundException("Status " + input.getStatusId() + " is not present in Issue " + issueId));

        IssueUpdate update = new IssueUpdate();
        update.setName(input.getName());
        update.setDescription(input.getDescription());
        update.setStatus(status);
        update.setTimeSpent(input.getTimeSpent());
        update.setUpdateAt(java.time.OffsetDateTime.now());
        update.setIssueAssignment(assignment);

        issue.setCurrentStatus(status);

        assignment.addIssueUpdate(update);
        issueUpdateDao.persist(update);

        // TODO Kafka producer
        // kafkaTemplate.send("issue-updates", new IssueUpdateEvent(update.getId(), issueId, author.getId()));

        return update;
    }
}
