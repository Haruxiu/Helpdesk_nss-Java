package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.issue.IssueBuildFilter;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.issue.IssuePersistFilter;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.issue.IssueValidationFilter;
import org.springframework.stereotype.Component;

@Component
public class CreateIssueChainFactory {

    private final IssueValidationFilter validation;
    private final IssueBuildFilter build;
    private final IssuePersistFilter persist;

    public CreateIssueChainFactory(
            IssueValidationFilter validation,
            IssueBuildFilter build,
            IssuePersistFilter persist
    ) {
        this.validation = validation;
        this.build = build;
        this.persist = persist;
    }

    public IssueHandler createChain() {
        validation
                .setNext(build)
                .setNext(persist);

        return validation;
    }
}


