package cz.cvut.fel.ear.helpdesk.service.impl;

import cz.cvut.fel.ear.helpdesk.dao.StatusDao;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.service.StatusService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class StatusServiceImpl implements StatusService {
    private final StatusDao statusDao;

    public StatusServiceImpl(StatusDao statusDao) {
        this.statusDao = statusDao;
    }

    @Transactional
    @Override
    public void createStatus(Status status) {
        Objects.requireNonNull(status);
        statusDao.persist(status);
    }

    @Transactional
    @Override
    public void updateStatus(Status status) {
        Objects.requireNonNull(status);
        statusDao.update(status);
    }

    @Transactional
    @Override
    public void deleteStatus(Long id) {
        Status status = statusDao.find(id)
                .orElseThrow(() -> new NotFoundException("Status with id " + id + " not found"));
        statusDao.remove(status);
    }

}
