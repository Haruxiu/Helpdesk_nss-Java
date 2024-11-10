package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.StatusDao;
import cz.cvut.fel.ear.helpdesk.model.Status;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StatusService {

    private final StatusDao statusDao;

    @Autowired
    public StatusService(StatusDao statusDao) {
        this.statusDao = statusDao;
    }

    public Status findById(Long id) {
        return statusDao.find(id);
    }

    public List<Status> findAll() {
        return statusDao.findAll();
    }

    public void save(Status status) {
        statusDao.persist(status);
    }

    public void update(Status status) {
        statusDao.update(status);
    }

    public void delete(Status status) {
        statusDao.remove(status);
    }
}
