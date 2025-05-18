package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueUpdateDao;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.Pipe;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.CreateIssueUpdateEntityFilter;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.EntityToIssueUpdateResponseFilter;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.LogIssueUpdateAuditFilter;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.ValidateIssueUpdateDTOFilter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class IssueUpdatePipelineFactory {

    private final IssueDao issueDao;
    private final IssueUpdateDao issueUpdateDao;

    public IssueUpdatePipelineFactory(IssueDao issueDao, IssueUpdateDao issueUpdateDao) {
        this.issueDao = issueDao;
        this.issueUpdateDao = issueUpdateDao;
    }

    public Pipe<IssueUpdateRequest, IssueUpdateResponse> create(Long issueId, Employee author) {
        ValidateIssueUpdateDTOFilter validate   = new ValidateIssueUpdateDTOFilter();
        CreateIssueUpdateEntityFilter create    = new CreateIssueUpdateEntityFilter(issueDao, issueUpdateDao, issueId, author);
        LogIssueUpdateAuditFilter      audit    = new LogIssueUpdateAuditFilter();
        EntityToIssueUpdateResponseFilter toDto = new EntityToIssueUpdateResponseFilter();

        List<Filter> filters = List.of(
                validate,
                create,
                audit,
                toDto
        );

        return input -> {
            Object current = input;
            for (Filter f : filters) {
                current = f.execute(current);
            }
            return (IssueUpdateResponse) current;
        };
    }
}
