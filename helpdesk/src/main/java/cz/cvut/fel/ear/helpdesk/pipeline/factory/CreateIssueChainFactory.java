package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.issue.*;
import org.springframework.stereotype.Component;

@Component
public class CreateIssueChainFactory {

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

    public IssueHandler createChain() {
        validation
                .setNext(build)
                .setNext(persist)
                .setNext(audit)
                .setNext(response);

        return validation;
    }
}


