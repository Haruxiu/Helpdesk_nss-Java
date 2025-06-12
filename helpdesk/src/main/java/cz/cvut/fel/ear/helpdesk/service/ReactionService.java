package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.ReactionDao;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.Reaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Objects;

@Service
public class ReactionService {

    private final ReactionDao reactionDao;

    @Autowired
    public ReactionService(ReactionDao reactionDao) {
        this.reactionDao = reactionDao;
    }

    /**
     * Finds a reaction by its unique identifier.
     *
     * @param id the unique identifier of the reaction to be retrieved
     * @return the Reaction entity with the specified ID, or null if no reaction is found
     */
    public Reaction findById(Long id) {
        return reactionDao.find(id).orElse(null);
    }

    /**
     * Creates a new reaction for an issue by a customer.
     * The reaction includes an emoji and a positive/negative sentiment indicator.
     *
     * @param customer   the Customer entity who is creating the reaction
     * @param issue      the Issue entity to which the reaction is being added
     * @param emoji      the emoji string representing the reaction
     * @param isPositive boolean indicating whether the reaction is positive (true) or negative (false)
     * @return the created Reaction entity
     * @throws NullPointerException if either customer or issue is null
     */
    @Transactional
    public Reaction createReaction(Customer customer, Issue issue, String emoji, Boolean isPositive) {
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
