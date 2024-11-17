package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueAssignmentDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueAssignment;
import cz.cvut.fel.ear.helpdesk.entities.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class IssueAssignmentService {
    private final IssueAssignmentDao issueAssignmentDao;

    @Autowired
    public IssueAssignmentService(IssueAssignmentDao issueAssignmentDao) {
        this.issueAssignmentDao = issueAssignmentDao;
    }
    @Transactional
    public IssueAssignment createIssueAssignment(Issue issue, Employee manager, Employee employee){
        IssueAssignment ia = new IssueAssignment();

        ia.setAssignAt(OffsetDateTime.now());
        Objects.requireNonNull(issue);
        ia.setIssue(issue);

        if(manager.getRole() != Role.MANAGER){
            throw new IllegalArgumentException("Role: " + manager.getRole() + " cannot assign issue");
        }

        ia.setAssignByManager(manager);
        manager.addAssignmentAssignByManager(ia);

        if(employee.getRole() != Role.EMPLOYEE){
            throw new IllegalArgumentException("Cannot assign issue to Role: " + employee.getRole());
        }
        ia.setAssignToEmployee(employee);

        issueAssignmentDao.persist(ia);
        return ia;
    }


}
