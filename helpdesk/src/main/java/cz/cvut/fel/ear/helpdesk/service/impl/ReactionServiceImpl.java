package cz.cvut.fel.ear.helpdesk.service.impl;

import cz.cvut.fel.ear.helpdesk.dao.ReactionDao;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.Reaction;
import cz.cvut.fel.ear.helpdesk.entities.factory.ReactionFactory;
import cz.cvut.fel.ear.helpdesk.service.ReactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class ReactionServiceImpl implements ReactionService {

    private final ReactionDao reactionDao;

    @Autowired
    public ReactionServiceImpl(ReactionDao reactionDao) {
        this.reactionDao = reactionDao;
    }

    @Override
    public Reaction findById(Long id) {
        return reactionDao.find(id).orElse(null);
    }


    @Transactional
    @Override
    public Reaction createReaction(Customer customer, Issue issue, String emoji, Boolean isPositive) {
        Objects.requireNonNull(issue);
        Objects.requireNonNull(customer);
        final Reaction reaction = ReactionFactory.create(customer, issue, emoji, isPositive);
        issue.addReaction(reaction);

        reactionDao.persist(reaction);
        return reaction;
    }

}
