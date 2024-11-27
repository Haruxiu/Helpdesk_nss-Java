package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.StatusDao;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StatusService {
    private final StatusDao statusDao;

    public StatusService(StatusDao statusDao) {
        this.statusDao = statusDao;
    }
    @Transactional
    public Status createStatus(String name, String color, Integer progress) {
        Status status = new Status();
        status.setName(name);
        status.setColor(color);
        status.setProgress(progress);
        statusDao.persist(status);
        return status;
    }
    @Transactional
    public void deleteStatus(Long id) {
        Status status = statusDao.find(id);
        if(status == null) {
            throw new IllegalArgumentException("Status with id " + id + " not found");
        }
        statusDao.remove(status);
    }
}
