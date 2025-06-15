package cz.cvut.fel.ear.helpdesk.entities.factory;

import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.Reaction;

import java.time.OffsetDateTime;

public class ReactionFactory {
    public static Reaction create(Customer customer, Issue issue, String emoji, Boolean isPositive) {
        final Reaction reaction = new Reaction();
        reaction.setCreatedAt(OffsetDateTime.now());
        reaction.setEmoji(emoji);
        reaction.setIssue(issue);
        reaction.setCustomer(customer);
        reaction.setIsPositive(isPositive);
        return reaction;
    }
}
