package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dto.IssueTypeRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueTypeResponse;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;

import java.util.List;

public interface IssueTypeService {
    /**
     * Creates a new issue type with the provided statuses.
     * The issue type must have statuses with 0% and 100% progress values.
     *
     * @param issueTypeRequest the request object containing the list of statuses for the new issue type
     * @throws LogicException if the provided statuses do not include both 0% and 100% progress values
     */
    void createIssueType(IssueTypeRequest issueTypeRequest);

    /**
     * Updates an existing issue type with new statuses.
     * This method also evicts the cache entry for the updated issue type.
     *
     * @param id               the unique identifier of the issue type to be updated
     * @param issueTypeRequest the request object containing the new list of statuses for the issue type
     * @throws NotFoundException if no issue type with the specified ID is found
     */
    void updateIssueType(Long id, IssueTypeRequest issueTypeRequest);

    /**
     * Deletes an issue type identified by its unique ID.
     * The issue type can only be deleted if it is not associated with any issues.
     * This method also evicts the cache entry for the deleted issue type.
     *
     * @param id the unique identifier of the issue type to be deleted
     * @throws LogicException if the issue type is still associated with existing issues
     */
    void deleteIssueType(Long id);

    /**
     * Retrieves an issue type by its unique identifier.
     * The result is cached to improve performance for subsequent requests.
     *
     * @param id the unique identifier of the issue type to be retrieved
     * @return an IssueTypeResponse DTO containing the details of the requested issue type
     * @throws NotFoundException if no issue type with the specified ID is found
     */
    IssueTypeResponse getIssueType(Long id);

    /**
     * Retrieves all issue types.
     * The result is cached to improve performance for subsequent requests.
     *
     * @return a list of IssueTypeResponse DTOs containing the details of all issue types
     */
    List<IssueTypeResponse> getAllIssueTypes();

}
