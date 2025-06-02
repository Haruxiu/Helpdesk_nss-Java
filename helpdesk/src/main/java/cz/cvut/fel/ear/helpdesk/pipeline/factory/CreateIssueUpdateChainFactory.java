package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueUpdateHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.issuetype.*;
import org.springframework.stereotype.Component;

@Component
public class CreateIssueUpdateChainFactory {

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

    public IssueUpdateHandler createChain() {
        validation
                .setNext(build)
                .setNext(persist)
                .setNext(audit)
                .setNext(response);
        return validation;
    }
}
