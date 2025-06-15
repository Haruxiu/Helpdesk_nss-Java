package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.Reaction;

public interface ReactionService {

    /**
     * Finds a reaction by its unique identifier.
     *
     * @param id the unique identifier of the reaction to be retrieved
     * @return the Reaction entity with the specified ID, or null if no reaction is found
     */
    Reaction findById(Long id);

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
    Reaction createReaction(Customer customer, Issue issue, String emoji, Boolean isPositive);
}
