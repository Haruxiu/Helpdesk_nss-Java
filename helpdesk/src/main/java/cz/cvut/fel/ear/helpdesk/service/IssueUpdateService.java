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

    /**
     * Creates a new issue update for a specific issue.
     * This method uses a pipeline pattern to process the update creation through various filters.
     *
     * @param issueId the unique identifier of the issue to be updated
     * @param request the request object containing the details of the update
     * @param author  the Employee entity representing the author of the update
     * @return an IssueUpdateResponse DTO containing the details of the created update
     */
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
