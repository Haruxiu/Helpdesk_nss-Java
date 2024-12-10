package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueAssignmentDao;
import cz.cvut.fel.ear.helpdesk.entities.IssueAssignment;
import cz.cvut.fel.ear.helpdesk.entities.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class IssueAssignmentService {
    private final IssueAssignmentDao issueAssignmentDao;

    @Autowired
    public IssueAssignmentService(IssueAssignmentDao issueAssignmentDao) {
        this.issueAssignmentDao = issueAssignmentDao;
    }

    @Transactional
    public IssueAssignment createIssueAssignment(IssueAssignment issueAssignment) {

        issueAssignment.setAssignAt(OffsetDateTime.now());

        if (issueAssignment.getAssignByManager().getRole() != Role.MANAGER) {
            throw new IllegalArgumentException("Role: " + issueAssignment.getAssignByManager().getRole() + " cannot assign issue");
        }

        issueAssignment.getAssignByManager().addAssignmentAssignByManager(issueAssignment);

        if (issueAssignment.getAssignToEmployee().getRole() != Role.EMPLOYEE) {
            throw new IllegalArgumentException("Cannot assign issue to Role: " + issueAssignment.getAssignToEmployee().getRole());
        }
        issueAssignmentDao.persist(issueAssignment);
        return issueAssignment;
    }

    @Transactional
    public void deleteIssueAssignment(Long id) {
        IssueAssignment issueAssignment = issueAssignmentDao.find(id);
        issueAssignment.getAssignByManager().removeAssignmentAssignByManager(issueAssignment);
        issueAssignmentDao.remove(issueAssignment);
    }


}
