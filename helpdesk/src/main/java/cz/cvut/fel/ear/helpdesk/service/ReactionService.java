package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.ReactionDao;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.Reaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class ReactionService {

    private final ReactionDao reactionDao;

    @Autowired
    public ReactionService(ReactionDao reactionDao) {
        this.reactionDao = reactionDao;
    }
    public Reaction findById(Long id) {
        return reactionDao.find(id);
    }
    @Transactional
    public Reaction createReaction(Customer customer, Issue issue, String emoji, Boolean isPositive){
        Objects.requireNonNull(issue);
        Objects.requireNonNull(customer);
        final Reaction reaction = new Reaction();
        reaction.setCreatedAt(OffsetDateTime.now());
        reaction.setEmoji(emoji);
        reaction.setIssue(issue);
        reaction.setCustomer(customer);
        reaction.setIsPositive(isPositive);
        issue.addReaction(reaction);
        reactionDao.persist(reaction);
        return reaction;
    }

}
