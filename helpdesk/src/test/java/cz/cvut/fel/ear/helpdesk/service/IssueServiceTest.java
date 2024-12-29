package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.AutoConfigureTestEntityManager;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cglib.proxy.Mixin;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
@Transactional
@AutoConfigureTestEntityManager
@TestPropertySource(locations = "classpath:application-test.properties")
@ActiveProfiles("test")
public class IssueServiceTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private IssueService sut;

    private Issue issue;
    @BeforeEach
    public void setUp(){
        Customer customer = Generator.generateCustomer();
        em.persist(customer);
        this.issue = Generator.generateIssue(customer);
        em.persist(issue);
    }
//    @Test
//    public void testAssigningIssueToEmployee(){
//        final Department department = Generator.generateDepartment();
//        em.persist(department);
//        final Employee employee = Generator.generateEmployee(Role.NORMAL_EMPLOYEE, department);
//        final Employee manager = Generator.generateEmployee(Role.MANAGER, department);
//        em.persist(employee);
//        em.persist(manager);
//        sut.assignIssueToEmployee(issue.getId(), manager, employee);
//
//        assertEquals(1, employee.getIssueAssignmentsAssignedToEmployee().size());
//        assertEquals(1, manager.getIssueAssignmentsAssignedToEmployee().size());
//        assertEquals(issue.getId(), employee.getIssueAssignmentsAssignedToEmployee().get(0).getIssue().getId());
//        assertEquals(issue.getId(), manager.getIssueAssignmentsAssignedByManager().get(0).getIssue().getId());
//    }
//    @Test
//    public void testAssigningIssueToDepartment(){
//        int numberEmployee = 3;
//        Department department = Generator.generateDepartment();
//        for(int i = 0; i < numberEmployee; i++){
//            department.addEmployee(Generator.generateEmployee(Role.NORMAL_EMPLOYEE, department));
//        }
//        em.persist(department);
//        Department departmentManager = Generator.generateDepartment();
//        em.persist(departmentManager);
//        final Employee manager = Generator.generateEmployee(Role.MANAGER, departmentManager);
//        em.persist(manager);
//        sut.assignIssueToDepartment(issue.getId(), manager, department);
//        assertEquals(numberEmployee, manager.getIssueAssignmentsAssignedToEmployee().size());
//        assertEquals(issue.getId(), manager.getIssueAssignmentsAssignedByManager().get(0).getIssue().getId());
//
//        for(int i = 0; i < numberEmployee; i++){
//            assertEquals(1, department.getEmployees().get(i).getIssueAssignmentsAssignedToEmployee().size());
//            Employee employee = department.getEmployees().get(i);
//            assertEquals(issue.getId(), employee.getIssueAssignmentsAssignedToEmployee().get(0).getIssue().getId());
//        }
//    }
    @Test
    public void testUpdateDeadlineForIssueBy1MoreDay(){
        OffsetDateTime deadline = OffsetDateTime.now().plusDays(1);
        sut.updateIssueDeadline(issue.getId(), deadline);
        assertEquals(deadline, issue.getDeadline());
    }
    @Test
    public void testUpdatePriorityForIssueBy1More(){
        int priority = issue.getPriority() + 1;
        sut.updateIssuePriority(issue.getId(), priority);
        assertEquals(priority, issue.getPriority());
    }
}
