package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueUpdateDao;
import cz.cvut.fel.ear.helpdesk.entities.IssueAssignment;
import cz.cvut.fel.ear.helpdesk.entities.IssueUpdate;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Objects;

@Service
public class IssueUpdateService {
    IssueUpdateDao issueUpdateDao;

    @Autowired
    public IssueUpdateService(IssueUpdateDao issueUpdateDao) {
        this.issueUpdateDao = issueUpdateDao;
    }
    @Transactional
    public IssueUpdate createIssueUpdate(IssueAssignment issueAssignment, String name, String description, Integer timeSpent, Status status){
        final IssueUpdate issueUpdate = new IssueUpdate();

        issueUpdate.setUpdateAt(OffsetDateTime.now());
        issueUpdate.setName(name);
        issueUpdate.setDescription(description);
        issueUpdate.setTimeSpent(timeSpent);
        // check if status exists in issue type
        if(!issueAssignment.getIssue().getIssueType().existStatus(status)){
            throw new NotFoundException("Cannot find " + status.getName() + " status in issue");
        }
        issueUpdate.setStatus(status);
        issueUpdate.setIssueAssignment(issueAssignment);
        // set status for issue
        issueAssignment.getIssue().setCurrentStatus(status);
        // add update to assignment
        issueAssignment.addIssueUpdate(issueUpdate);
        issueUpdateDao.persist(issueUpdate);
        return issueUpdate;
    }

}
