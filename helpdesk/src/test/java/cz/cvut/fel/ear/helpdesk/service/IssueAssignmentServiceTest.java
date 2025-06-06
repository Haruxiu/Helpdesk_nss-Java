package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.cache.CacheTest;
import cz.cvut.fel.ear.helpdesk.dao.DepartmentDao;
import cz.cvut.fel.ear.helpdesk.dao.EmployeeDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueAssignmentDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dto.IssueAssignmentRequest;
import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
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

@SpringBootTest
@Transactional
@AutoConfigureTestEntityManager
@TestPropertySource(locations = "classpath:application-test.properties")
@ActiveProfiles("test")
public class IssueAssignmentServiceTest extends CacheTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private IssueAssignmentService issueAssignmentService;

    private Issue issue;

    @BeforeEach
    public void setUp(){
        Customer customer = Generator.generateCustomer();
        em.persist(customer);

        this.issue = Generator.generateIssue(customer);
        em.persist(issue);
    }

    @Test
    public void testAssigningIssueToEmployee(){
        Department department = Generator.generateDepartment();
        em.persist(department);

        Employee employee = Generator.generateEmployee(Role.NORMAL_EMPLOYEE, department);
        Employee manager = Generator.generateEmployee(Role.MANAGER, department);
        em.persist(employee);
        em.persist(manager);

        IssueAssignmentRequest request = new IssueAssignmentRequest();
        request.setAssignToEmployeeId(employee.getId());

        issueAssignmentService.createIssueAssignmentForEmployee(issue.getId(), request, manager);

        em.flush();
        em.refresh(employee);
        em.refresh(manager);

        assertEquals(1, employee.getIssueAssignmentsAssignedToEmployee().size(), "Employee should have one assignment.");
        assertEquals(1, manager.getIssueAssignmentsAssignedByManager().size(), "Manager should have one assignment.");
        assertEquals(issue.getId(), employee.getIssueAssignmentsAssignedToEmployee().get(0).getIssue().getId(),
                "Assigned issue ID should match.");
        assertEquals(issue.getId(), manager.getIssueAssignmentsAssignedByManager().get(0).getIssue().getId(),
                "Assigned issue ID should match.");
    }

    @Test
    public void testAssigningIssueToDepartment(){
        int numberOfEmployees = 3;

        Department department = Generator.generateDepartment();

        for(int i = 0; i < numberOfEmployees; i++){
            Employee employee = Generator.generateEmployee(Role.NORMAL_EMPLOYEE, department);
            department.addEmployee(employee);
            em.persist(employee);
        }
        em.persist(department);

        Department managerDepartment = Generator.generateDepartment();
        em.persist(managerDepartment);
        Employee manager = Generator.generateEmployee(Role.MANAGER, managerDepartment);
        em.persist(manager);

        IssueAssignmentRequest request = new IssueAssignmentRequest();
        request.setDepartmentId(department.getId());

        issueAssignmentService.createIssueAssignmentForDepartment(issue.getId(), request, manager);

        em.flush();
        em.refresh(manager);
        for(Employee employee : department.getEmployees()){
            em.refresh(employee);
        }

        assertEquals(3, manager.getIssueAssignmentsAssignedByManager().size(),
                "Manager should have one assignment record for each employee.");
        assertEquals(issue.getId(), manager.getIssueAssignmentsAssignedByManager().get(0).getIssue().getId(),
                "Assigned issue ID should match.");

        for(Employee employee : department.getEmployees()){
            assertEquals(1, employee.getIssueAssignmentsAssignedToEmployee().size(),
                    "Each employee should have one assignment.");
            assertEquals(issue.getId(), employee.getIssueAssignmentsAssignedToEmployee().get(0).getIssue().getId(),
                    "Assigned issue ID should match.");
        }
    }
}
