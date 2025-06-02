package cz.cvut.fel.ear.helpdesk.pipeline.context;

import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueUpdate;

public class IssueUpdateContext {

    private IssueUpdateRequest request;
    private Long issueId;
    private Employee author;

    private Issue issue;
    private IssueUpdate issueUpdate;
    private IssueUpdateResponse response;

    public IssueUpdateRequest getRequest() { return request; }
    public void setRequest(IssueUpdateRequest request) { this.request = request; }

    public Long getIssueId() { return issueId; }
    public void setIssueId(Long issueId) { this.issueId = issueId; }

    public Employee getAuthor() { return author; }
    public void setAuthor(Employee author) { this.author = author; }

    public Issue getIssue() { return issue; }
    public void setIssue(Issue issue) { this.issue = issue; }

    public IssueUpdate getIssueUpdate() { return issueUpdate; }
    public void setIssueUpdate(IssueUpdate issueUpdate) { this.issueUpdate = issueUpdate; }

    public IssueUpdateResponse getResponse() { return response; }
    public void setResponse(IssueUpdateResponse response) { this.response = response; }
}
