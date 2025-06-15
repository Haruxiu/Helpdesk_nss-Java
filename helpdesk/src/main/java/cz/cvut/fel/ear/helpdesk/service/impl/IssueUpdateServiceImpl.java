package cz.cvut.fel.ear.helpdesk.service.impl;

import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.pipes.context.IssueUpdateContext;
import cz.cvut.fel.ear.helpdesk.pipes.factory.CreateIssueUpdateChainFactory;
import cz.cvut.fel.ear.helpdesk.pipes.filters.Filter;
import cz.cvut.fel.ear.helpdesk.service.IssueUpdateService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IssueUpdateServiceImpl implements IssueUpdateService {

    private final CreateIssueUpdateChainFactory chainFactory;

    public IssueUpdateServiceImpl(CreateIssueUpdateChainFactory chainFactory) {
        this.chainFactory = chainFactory;
    }

    @Transactional
    public IssueUpdateResponse createIssueUpdate(Long issueId,
                                                 IssueUpdateRequest request,
                                                 Employee author) {
        IssueUpdateContext ctx = IssueUpdateContext.builder()
                .issueId(issueId)
                .request(request)
                .author(author)
                .build();

        Filter<IssueUpdateContext> chain = chainFactory.createChain();
        chain.process(ctx);

        return ctx.getResponse();
    }
}
