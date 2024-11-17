package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.ReactionDao;
import cz.cvut.fel.ear.helpdesk.entities.Reaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReactionService {

    private final ReactionDao reactionDao;

    @Autowired
    public ReactionService(ReactionDao reactionDao) {
        this.reactionDao = reactionDao;
    }

    public Reaction findById(Integer id) {
        return reactionDao.find(id);
    }

    public List<Reaction> findAll() {
        return reactionDao.findAll();
    }

    public void save(Reaction reaction) {
        reactionDao.persist(reaction);
    }

    public void update(Reaction reaction) {
        reactionDao.update(reaction);
    }

    public void delete(Reaction reaction) {
        reactionDao.remove(reaction);
    }
}
