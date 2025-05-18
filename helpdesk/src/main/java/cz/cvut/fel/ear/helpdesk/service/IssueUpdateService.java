package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueUpdateDao;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateRequest;
import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.pipeline.factory.IssueUpdatePipelineFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class IssueUpdateService {
    IssueUpdateDao issueUpdateDao;
    IssueDao issueDao;

    private final IssueUpdatePipelineFactory pipelineFactory;

    @Autowired
    public IssueUpdateService(IssueUpdateDao issueUpdateDao, IssueDao issueDao, IssueUpdatePipelineFactory pipelineFactory) {
        this.issueUpdateDao = issueUpdateDao;
        this.issueDao = issueDao;
        this.pipelineFactory = pipelineFactory;
    }

    @Transactional
    public void createIssueUpdate(Long issueId, IssueUpdateRequest request, Employee employee) {
        pipelineFactory
                .create(issueId, employee)
                .process(request);
    }
}
