package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueUpdateContext;
import cz.cvut.fel.ear.helpdesk.pipeline.factory.CreateIssueUpdateChainFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IssueUpdateService {

    private final CreateIssueUpdateChainFactory chainFactory;

    public IssueUpdateService(CreateIssueUpdateChainFactory chainFactory) {
        this.chainFactory = chainFactory;
    }

    @Transactional
    public IssueUpdateResponse createIssueUpdate(Long issueId,
                                                 IssueUpdateRequest request,
                                                 Employee author) {
        IssueUpdateContext ctx = new IssueUpdateContext();
        ctx.setIssueId(issueId);
        ctx.setRequest(request);
        ctx.setAuthor(author);

        Filter<IssueUpdateContext> chain = chainFactory.createChain();
        chain.process(ctx);

        return ctx.getResponse();
    }
}
