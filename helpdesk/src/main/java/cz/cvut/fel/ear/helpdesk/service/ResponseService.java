package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.ResponseDao;
import cz.cvut.fel.ear.helpdesk.entities.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResponseService {

    private final ResponseDao responseDao;

    @Autowired
    public ResponseService(ResponseDao responseDao) {
        this.responseDao = responseDao;
    }

    public Response findById(Long id) {
        return responseDao.find(id).orElse(null);
    }

    public List<Response> findAll() {
        return responseDao.findAll();
    }

    public void save(Response response) {
        responseDao.persist(response);
    }

    public void update(Response response) {
        responseDao.update(response);
    }

    public void delete(Response response) {
        responseDao.remove(response);
    }
}
