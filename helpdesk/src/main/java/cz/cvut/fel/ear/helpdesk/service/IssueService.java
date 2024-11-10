package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.model.Issue;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class IssueService {

    private final IssueDao issueDao;

    public IssueService(IssueDao issueDao) {
        this.issueDao = issueDao;
    }

    @Transactional
    public void createIssue(Issue issue) {
        issueDao.persist(issue);
    }

    public Issue getIssue(Long id) {
        return issueDao.find(id);
    }

    public List<Issue> getAllIssues() {
        return issueDao.findAll();
    }

    @Transactional
    public Issue updateIssue(Issue issue) {
        return issueDao.update(issue);
    }

    @Transactional
    public void deleteIssue(Issue issue) {
        issueDao.remove(issue);
    }
}
