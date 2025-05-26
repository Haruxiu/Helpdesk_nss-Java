package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.StatusDao;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class StatusService {
    private final StatusDao statusDao;

    public StatusService(StatusDao statusDao) {
        this.statusDao = statusDao;
    }

    @Transactional
    public void createStatus(Status status) {
        Objects.requireNonNull(status);
        statusDao.persist(status);
    }

    @Transactional
    public void updateStatus(Status status) {
        Objects.requireNonNull(status);
        statusDao.update(status);
    }

    @Transactional
    public void deleteStatus(Long id) {
        Status status = statusDao.find(id)
                .orElseThrow(() -> new NotFoundException("Status with id " + id + " not found"));
        statusDao.remove(status);
    }

    @Cacheable(value = "status", key = "#id")
    public Status getStatus(Long id) {
        return statusDao.find(id)
                .orElseThrow(() -> new NotFoundException("Status with id " + id + " not found"));
    }

    @Cacheable("statuses")
    public List<Status> getAllStatuses() {
        return statusDao.findAll();
    }
}
