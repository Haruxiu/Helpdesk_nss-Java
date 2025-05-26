package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueUpdateHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.handlers.*;
import org.springframework.stereotype.Component;

@Component
public class IssueUpdateChainFactory {

    private final IssueUpdateValidationHandler validation;
    private final IssueUpdateBuildHandler build;
    private final IssueUpdatePersistHandler persist;
    private final LogIssueUpdateAuditHandler audit;
    private final IssueUpdateResponseHandler response;

    public IssueUpdateChainFactory(
            IssueUpdateValidationHandler validation,
            IssueUpdateBuildHandler build,
            IssueUpdatePersistHandler persist,
            LogIssueUpdateAuditHandler audit,
            IssueUpdateResponseHandler response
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
