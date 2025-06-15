package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;

public interface StatusService {
    /**
     * Creates a new status by persisting the given Status entity to the database.
     *
     * @param status the Status entity to be persisted
     * @throws NullPointerException if the provided status is null
     */
    void createStatus(Status status);

    /**
     * Updates an existing status in the database.
     *
     * @param status the Status entity with updated information to be persisted
     * @throws NullPointerException if the provided status is null
     */
    void updateStatus(Status status);

    /**
     * Deletes a status identified by its unique ID.
     *
     * @param id the unique identifier of the status to be deleted
     * @throws NotFoundException if no status with the specified ID is found
     */
    void deleteStatus(Long id);
}
