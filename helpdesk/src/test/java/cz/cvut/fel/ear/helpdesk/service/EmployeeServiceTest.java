package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.AutoConfigureTestEntityManager;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
@AutoConfigureTestEntityManager
@TestPropertySource(locations = "classpath:application-test.properties")
@Profile("test")
public class EmployeeServiceTest {
    @Autowired
    private TestEntityManager em;

    @Autowired
    private EmployeeService sut;

    @Autowired
    IssueAssignmentService issueAssignmentService;

    @Test
    public void testRemoveAssigmentFromEmployee(){
        Customer customer = Generator.generateCustomer();
        em.persist(customer);
        Issue issue = Generator.generateIssue(customer);
        em.persist(issue);
        Department department = Generator.generateDepartment();
        Employee manager = Generator.generateEmployee(Role.MANAGER, department);
        Employee employee = Generator.generateEmployee(Role.EMPLOYEE, department);
        em.persist(manager);
        em.persist(employee);
        em.persist(department);
        IssueAssignment issueAssignment = new IssueAssignment();
        issueAssignment.setAssignByManager(manager);
        issueAssignment.setAssignToEmployee(employee);
        issueAssignment.setIssue(issue);
        issueAssignmentService.createIssueAssignment(issueAssignment);
        sut.removeIssueAssignmentFromEmployee(employee.getId(), issue.getId());

        assertTrue(employee.getIssueAssignmentsAssignedToEmployee().isEmpty());
    }
}
