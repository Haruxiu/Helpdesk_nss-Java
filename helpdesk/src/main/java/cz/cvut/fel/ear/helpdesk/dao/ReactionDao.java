package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.model.Reaction;
import org.springframework.stereotype.Repository;

@Repository
public class ReactionDao extends BaseDao<Reaction> {

    public ReactionDao() {
        super(Reaction.class);
    }

    // Add any specific methods for Reaction if needed
}
