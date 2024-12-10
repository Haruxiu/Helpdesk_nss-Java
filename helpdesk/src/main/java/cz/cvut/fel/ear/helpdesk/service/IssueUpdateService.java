package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueUpdateDao;
import cz.cvut.fel.ear.helpdesk.entities.IssueUpdate;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class IssueUpdateService {
    IssueUpdateDao issueUpdateDao;

    @Autowired
    public IssueUpdateService(IssueUpdateDao issueUpdateDao) {
        this.issueUpdateDao = issueUpdateDao;
    }

    @Transactional
    public IssueUpdate createIssueUpdate(IssueUpdate issueUpdate) {
        issueUpdate.setUpdateAt(OffsetDateTime.now());
        // check if status exists in issue type
        if (!issueUpdate.getIssueAssignment().getIssue().getIssueType().existStatus(issueUpdate.getStatus())) {
            throw new NotFoundException("Cannot find " + issueUpdate.getStatus().getName() + " status in issue");
        }
        // set status for issue
        issueUpdate.getIssueAssignment().getIssue().setCurrentStatus(issueUpdate.getStatus());
        // add update to assignment
        issueUpdate.getIssueAssignment().addIssueUpdate(issueUpdate);
        issueUpdateDao.persist(issueUpdate);
        return issueUpdate;
    }

}
