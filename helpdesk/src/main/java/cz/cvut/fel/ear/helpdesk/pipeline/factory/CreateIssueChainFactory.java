package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.issue.*;
import org.springframework.stereotype.Component;

/**
 * Factory class for creating a processing chain for issue creation.
 */
@Component
public class CreateIssueChainFactory extends AbstractChainFactory<IssueContext> {

    private final IssueValidationFilter validation;
    private final IssueBuildFilter build;
    private final IssuePersistFilter persist;
    private final LogIssueAuditFilter audit;
    private final IssueResponseFilter response;

    public CreateIssueChainFactory(
            IssueValidationFilter validation,
            IssueBuildFilter build,
            IssuePersistFilter persist,
            LogIssueAuditFilter audit,
            IssueResponseFilter response
    ) {
        this.validation = validation;
        this.build = build;
        this.persist = persist;
        this.audit = audit;
        this.response = response;
    }

    @Override
    public Filter<IssueContext> createChain() {
        return buildChain(validation, build, persist, audit, response);
    }
}


