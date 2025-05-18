package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.exception.ValidationException;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Component
public class AutoSetDeadlineFilter implements Filter<Issue, Issue> {

    private final IssueDao issueDao;

    public AutoSetDeadlineFilter(IssueDao issueDao) {
        this.issueDao = issueDao;
    }

    @Override
    @Transactional
    public Issue execute(Issue input) {
        input.setDeadline(OffsetDateTime.now().plusDays(7)); // Default deadline: 7 days from creation
        issueDao.update(input);
        return input;
    }
}
