package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.*;
import jdk.jfr.Category;
import org.springframework.stereotype.Component;

@Component
public class UpdateIssueChainFactory {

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

    public IssueHandler createChain() {
        validation
                .setNext(fetch)
                .setNext(update)
                .setNext(persist)
                .setNext(audit);

        return validation;
    }
}