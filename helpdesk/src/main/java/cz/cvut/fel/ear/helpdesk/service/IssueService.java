package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.dto.Issue.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.dto.modelDto.EmployeeDto;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

public interface IssueService {

    /**
     * Creates a new issue based on the provided request and associates it with the specified customer.
     * This method uses a pipeline pattern to process the issue creation through various filters.
     *
     * @param request the request object containing all necessary information to create the issue
     * @param userId  the unique identifier of the customer who is creating the issue
     * @return a GetIssueResponse DTO containing the details of the created issue
     */
    GetIssueResponse createIssue(CreateIssueRequest request, Long userId);


    /**
     * Retrieves an issue by its unique identifier using a cache-aside implementation.
     * If the issue is in the cache, it is returned directly; otherwise, it is fetched from the database
     * and then stored in the cache for future requests.
     *
     * @param id the unique identifier of the issue to be retrieved
     * @return a GetIssueResponse DTO containing the details of the requested issue
     * @throws NotFoundException if no issue with the specified ID is found
     */
    GetIssueResponse getIssue(Long id);

    /**
     * Retrieves an issue by its unique identifier directly from the cache.
     * If the issue is not in the cache, it is fetched from the database and then stored in the cache.
     * This method uses Spring's declarative caching mechanism.
     *
     * @param id the unique identifier of the issue to be retrieved
     * @return a GetIssueResponse DTO containing the details of the requested issue
     * @throws NotFoundException if no issue with the specified ID is found
     */
    GetIssueResponse getIssueFromCache(Long id);


    /**
     * Updates an existing issue with the information provided in the request.
     * This method evicts all cache entries related to the issue and uses a pipeline pattern
     * to process the update through various filters.
     *
     * @param issueId the unique identifier of the issue to be updated
     * @param request the request object containing the updated information for the issue
     * @throws NotFoundException if the issue or issue type specified in the request does not exist
     */
    @Transactional
    void updateIssue(Long issueId, UpdateIssueRequest request);

    /**
     * Deletes an issue identified by its unique ID, but only if the requesting customer
     * is the one who created the issue. This method also evicts all cache entries related to the issue.
     *
     * @param id         the unique identifier of the issue to be deleted
     * @param customerId the unique identifier of the customer requesting the deletion
     * @throws LogicException if the requesting customer is not the creator of the issue
     */
    void deleteIssue(Long id, Long customerId);

    /**
     * Updates the deadline of an existing issue. The new deadline must be in the future.
     * This method also evicts all cache entries related to the issue.
     *
     * @param issueId     the unique identifier of the issue whose deadline is to be updated
     * @param newDeadline the new deadline date and time for the issue
     * @throws NotFoundException if no issue with the specified ID is found
     * @throws LogicException    if the new deadline is null or not in the future
     */
    void updateIssueDeadline(Long issueId, OffsetDateTime newDeadline);

    /**
     * Updates the priority of an existing issue.
     * This method also evicts all cache entries related to the issue.
     *
     * @param issueId     the unique identifier of the issue whose priority is to be updated
     * @param newPriority the new priority value for the issue
     * @throws NotFoundException if no issue with the specified ID is found
     */
    void updateIssuePriority(Long issueId, int newPriority);

    /**
     * Retrieves all employees assigned to a specific issue.
     * The results are cached to improve performance for subsequent requests.
     *
     * @param id the unique identifier of the issue whose assigned employees are to be retrieved
     * @return a list of EmployeeDto objects representing the employees assigned to the issue
     * @throws NotFoundException if no issue with the specified ID is found
     */
    List<EmployeeDto> getEmployeesAssignToIssue(Long id);

    /**
     * Retrieves all updates for a specific issue, sorted by the date of update.
     * The results are cached to improve performance for subsequent requests.
     *
     * @param id the unique identifier of the issue whose updates are to be retrieved
     * @return a list of IssueUpdateResponse DTOs representing the updates for the issue, sorted by update date
     */
    List<IssueUpdateResponse> getAllIssueUpdatesFromIssue(Long id);
}
