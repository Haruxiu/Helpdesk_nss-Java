package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.StatusDao;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class StatusService {
    private final StatusDao statusDao;

    public StatusService(StatusDao statusDao) {
        this.statusDao = statusDao;
    }

    /**
     * Creates a new status by persisting the given Status entity to the database.
     *
     * @param status the Status entity to be persisted
     * @throws NullPointerException if the provided status is null
     */
    @Transactional
    public void createStatus(Status status) {
        Objects.requireNonNull(status);
        statusDao.persist(status);
    }

    /**
     * Updates an existing status in the database.
     *
     * @param status the Status entity with updated information to be persisted
     * @throws NullPointerException if the provided status is null
     */
    @Transactional
    public void updateStatus(Status status) {
        Objects.requireNonNull(status);
        statusDao.update(status);
    }

    /**
     * Deletes a status identified by its unique ID.
     *
     * @param id the unique identifier of the status to be deleted
     * @throws NotFoundException if no status with the specified ID is found
     */
    @Transactional
    public void deleteStatus(Long id) {
        Status status = statusDao.find(id)
                .orElseThrow(() -> new NotFoundException("Status with id " + id + " not found"));
        statusDao.remove(status);
    }

}
