package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.entities.Employee;

public interface IssueUpdateService {
    /**
     * Creates a new issue update for a specific issue.
     * This method uses a pipeline pattern to process the update creation through various filters.
     *
     * @param issueId the unique identifier of the issue to be updated
     * @param request the request object containing the details of the update
     * @param author  the Employee entity representing the author of the update
     * @return an IssueUpdateResponse DTO containing the details of the created update
     */
    IssueUpdateResponse createIssueUpdate(Long issueId, IssueUpdateRequest request, Employee author);
}
