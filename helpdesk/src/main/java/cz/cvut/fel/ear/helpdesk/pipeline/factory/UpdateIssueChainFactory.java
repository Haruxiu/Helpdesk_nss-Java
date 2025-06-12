package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.issue.*;
import org.springframework.stereotype.Component;

/*
 * Factory class for creating a processing chain for issue updates.
 */
@Component
public class UpdateIssueChainFactory extends AbstractChainFactory<IssueContext> {

    private final IssueValidationFilter validation;
    private final IssueFetchFilter fetch;
    private final IssueUpdateFilter update;
    private final IssuePersistFilter persist;
    private final LogIssueAuditFilter audit;

    public UpdateIssueChainFactory(
            IssueValidationFilter validation,
            IssueFetchFilter fetch,
            IssueUpdateFilter update,
            IssuePersistFilter persist,
            LogIssueAuditFilter audit
    ) {
        this.validation = validation;
        this.fetch = fetch;
        this.update = update;
        this.persist = persist;
        this.audit = audit;
    }

    @Override
    public Filter<IssueContext> createChain() {
        return buildChain(fetch, validation, update, audit, persist);
    }
}