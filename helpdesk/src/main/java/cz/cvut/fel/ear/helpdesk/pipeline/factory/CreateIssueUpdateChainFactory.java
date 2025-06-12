package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueUpdateContext;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.issuetype.*;
import org.springframework.stereotype.Component;

/**
 * Factory class for creating a processing chain for issue updates.
 */
@Component
public class CreateIssueUpdateChainFactory extends AbstractChainFactory<IssueUpdateContext> {

    private final IssueUpdateValidationFilter validation;
    private final IssueUpdateBuildFilter build;
    private final IssueUpdatePersistFilter persist;
    private final LogIssueUpdateAuditFilter audit;
    private final IssueUpdateResponseFilter response;

    public CreateIssueUpdateChainFactory(
            IssueUpdateValidationFilter validation,
            IssueUpdateBuildFilter build,
            IssueUpdatePersistFilter persist,
            LogIssueUpdateAuditFilter audit,
            IssueUpdateResponseFilter response
    ) {
        this.validation = validation;
        this.build = build;
        this.persist = persist;
        this.audit = audit;
        this.response = response;
    }

    @Override
    public Filter<IssueUpdateContext> createChain() {
        return buildChain(validation, build, persist, audit, response);
    }

}
