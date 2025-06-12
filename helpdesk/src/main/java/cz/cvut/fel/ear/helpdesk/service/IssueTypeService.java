package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import cz.cvut.fel.ear.helpdesk.dao.IssueTypeDao;
import cz.cvut.fel.ear.helpdesk.dao.StatusDao;
import cz.cvut.fel.ear.helpdesk.dto.IssueTypeRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueTypeResponse;
import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class IssueTypeService {
    private final IssueTypeDao issueTypeDao;
    private final StatusDao statusDao;

    public IssueTypeService(IssueTypeDao issueTypeDao, StatusDao statusDao) {
        this.issueTypeDao = issueTypeDao;
        this.statusDao = statusDao;
    }

    /**
     * Creates a new issue type with the provided statuses.
     * The issue type must have statuses with 0% and 100% progress values.
     *
     * @param issueTypeRequest the request object containing the list of statuses for the new issue type
     * @throws LogicException if the provided statuses do not include both 0% and 100% progress values
     */
    @Transactional
    public void createIssueType(IssueTypeRequest issueTypeRequest) {
        // Issue type must have status with 0% and 100%
        IssueType issueType = new IssueType();
        List<Status> statuses = issueTypeRequest.getStatuses();
        if (statuses.stream().noneMatch(status -> status.getProgress().equals(0) || status.getProgress().equals(100))) {
            throw new LogicException("Missing statuses with 0% and 100%");
        }
        statuses.forEach(status -> status.setIssueType(issueType));
        issueType.setStatuses(statuses);
        issueTypeDao.persist(issueType);
    }

    /**
     * Updates an existing issue type with new statuses.
     * This method also evicts the cache entry for the updated issue type.
     *
     * @param id               the unique identifier of the issue type to be updated
     * @param issueTypeRequest the request object containing the new list of statuses for the issue type
     * @throws NotFoundException if no issue type with the specified ID is found
     */
    @CacheEvict(value = RedisCacheConfig.ISSUE_TYPE_CACHE, key = "#id")
    @Transactional
    public void updateIssueType(Long id, IssueTypeRequest issueTypeRequest) {
        IssueType issueType = issueTypeDao.find(id)
                .orElseThrow(() -> new NotFoundException("Issue type with ID " + id + " does not exist."));

        List<Status> statuses = issueTypeRequest.getStatuses();
        statuses.forEach(status -> status.setIssueType(issueType));
        issueType.getStatuses().clear();
        issueType.getStatuses().addAll(statuses);
        issueTypeDao.update(issueType);
    }

    /**
     * Deletes an issue type identified by its unique ID.
     * The issue type can only be deleted if it is not associated with any issues.
     * This method also evicts the cache entry for the deleted issue type.
     *
     * @param id the unique identifier of the issue type to be deleted
     * @throws LogicException if the issue type is still associated with existing issues
     */
    @CacheEvict(value = RedisCacheConfig.ISSUE_TYPE_CACHE, key = "#id")
    @Transactional
    public void deleteIssueType(Long id) {
        Optional<IssueType> issueType = issueTypeDao.find(id);
        if (issueType.isPresent()) {
            if (issueType.get().getIssues().isEmpty()) {
                issueTypeDao.remove(issueType.get());
            } else {
                throw new LogicException("Issue type is still used by some issues");
            }
        }
    }

    /**
     * Retrieves an issue type by its unique identifier.
     * The result is cached to improve performance for subsequent requests.
     *
     * @param id the unique identifier of the issue type to be retrieved
     * @return an IssueTypeResponse DTO containing the details of the requested issue type
     * @throws NotFoundException if no issue type with the specified ID is found
     */
    @Cacheable(value = RedisCacheConfig.ISSUE_TYPE_CACHE, key = "#id")
    public IssueTypeResponse getIssueType(Long id) {
        IssueType issueType = issueTypeDao.find(id)
                .orElseThrow(() -> new NotFoundException("Issue type with ID " + id + " does not exist."));
        return new IssueTypeResponse(issueType);
    }

    @Cacheable(value = RedisCacheConfig.ISSUE_TYPES_CACHE, sync = true)
    public List<IssueTypeResponse> getAllIssueTypes() {
        return issueTypeDao.findAll().stream()
                .map(IssueTypeResponse::new)
                .toList();
    }
}
