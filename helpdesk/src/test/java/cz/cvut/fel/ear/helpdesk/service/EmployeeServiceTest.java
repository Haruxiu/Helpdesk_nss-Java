package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.cache.CacheTest;
import cz.cvut.fel.ear.helpdesk.dto.IssueAssignmentRequest;
import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
import cz.cvut.fel.ear.helpdesk.service.impl.EmployeeServiceImpl;
import cz.cvut.fel.ear.helpdesk.service.impl.IssueAssignmentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.AutoConfigureTestEntityManager;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Transactional
@AutoConfigureTestEntityManager
@TestPropertySource(locations = "classpath:application-test.properties")
@ActiveProfiles("test")
public class EmployeeServiceTest extends CacheTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private EmployeeServiceImpl sut;

    @Autowired
    private IssueAssignmentServiceImpl issueAssignmentService;

    private Customer customer;
    private Issue issue;
    private Department department;
    private Employee manager;
    private Employee employee;

    @BeforeEach
    public void setUp() {
        customer = Generator.generateCustomer();
        em.persist(customer);

        issue = Generator.generateIssue(customer);
        em.persist(issue);

        department = Generator.generateDepartment();
        em.persist(department);

        manager = Generator.generateEmployee(Role.MANAGER, department);
        em.persist(manager);

        employee = Generator.generateEmployee(Role.NORMAL_EMPLOYEE, department);
        em.persist(employee);

        em.flush();
    }

    @Test
    public void testRemoveAssignmentFromEmployee() {
        IssueAssignmentRequest request = new IssueAssignmentRequest();
        request.setAssignToEmployeeId(employee.getId());

        issueAssignmentService.createIssueAssignmentForEmployee(issue.getId(), request, manager);

        em.flush();

        Issue updatedIssue = em.find(Issue.class, issue.getId());
        System.out.println(issue.getId());
        System.out.println(employee.getId());
        assertNotNull(updatedIssue, "Issue should exist.");
        assertEquals(0, updatedIssue.getIssueAssignments().size());

        updatedIssue = em.find(Issue.class, issue.getId());
        assertEquals(0, updatedIssue.getIssueAssignments().size());

        Employee updatedManager = em.find(Employee.class, manager.getId());

        assertNotNull(updatedManager, "Manager should exist.");
        assertEquals(1, updatedManager.getIssueAssignmentsAssignedByManager().size());

        Employee updatedEmployee = em.find(Employee.class, employee.getId());
        assertNotNull(updatedEmployee, "Employee should exist.");
        assertEquals(1, updatedEmployee.getIssueAssignmentsAssignedToEmployee().size());
    }
}
