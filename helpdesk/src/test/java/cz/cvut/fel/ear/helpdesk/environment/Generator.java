package cz.cvut.fel.ear.helpdesk.environment;

import cz.cvut.fel.ear.helpdesk.entities.*;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Generator {
    private static final Random RAND = new Random();

    public static int randomInt() {
        return RAND.nextInt();
    }

    public static int randomInt(int max) {
        return RAND.nextInt(max);
    }

    public static int randomInt(int min, int max) {
        assert min >= 0;
        assert min < max;

        int result;
        do {
            result = randomInt(max);
        } while (result < min);
        return result;
    }

    public static boolean randomBoolean() {
        return RAND.nextBoolean();
    }

    public static Integer generateRandomId() {
        return (int) (Math.random() * 1_000_000);
    }

    public static Customer generateCustomer() {
        Random random = new Random();
        StringBuilder numberString = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            numberString.append(random.nextInt(10));
        }
        final Customer customer = new Customer();
        customer.setFirstName("FirstName" + randomInt());
        customer.setLastName("LastName" + randomInt());
        customer.setUsername("username" + randomInt());
        customer.setPassword(Integer.toString(randomInt()));
        customer.setAddress("Address " + randomInt());
        customer.setEmail("Username" + randomInt() + "@kbss.felk.cvut.cz");
        customer.setPhoneNumber(numberString.toString());
        return customer;
    }

    public static Employee generateEmployee(Role role, Department department) {
        Random random = new Random();
        StringBuilder numberString = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            numberString.append(random.nextInt(10));
        }
        final Employee emp = new Employee();
        emp.setFirstName("FirstName" + randomInt());
        emp.setLastName("LastName" + randomInt());
        emp.setUsername("username" + randomInt());
        emp.setPassword(Integer.toString(randomInt()));
        emp.setEmail("username" + randomInt() + "@kbss.felk.cvut.cz");
        emp.setAddress("Address " + randomInt());
        emp.setPhoneNumber(numberString.toString());
        emp.setYearOfExperience(randomInt(10));
        emp.setDepartment(department);
        emp.setRole(role);
        return emp;
    }

    public static Department generateDepartment() {
        Department department = new Department();
        department.setDescription("Description... ");
        department.setName("Department num " + randomInt());
        return department;
    }

    public static Issue generateIssue(Customer customer) {
        final Issue issue = new Issue();
        issue.setDescription("Test Issue " + System.currentTimeMillis());
        issue.setCreatedAt(OffsetDateTime.now());
        issue.setCustomer(customer);
        issue.setName("TestIssue " + randomInt());
        issue.setDeadline(OffsetDateTime.now().plusDays(randomInt(5)));
        issue.setPriority(randomInt());
        return issue;
    }

    public static Comment generateComment(Issue issue) {
        final Comment comment = new Comment();
        comment.setText("Text Text Text" + randomInt());
        comment.setCreatedAt(OffsetDateTime.now());
        comment.setIsPositive(randomBoolean());
        comment.setCustomer(issue.getCustomer());
        comment.setIssue(issue);
        return comment;
    }

    public static Status generateStatus() {
        final Status status = new Status();
        status.setName("Status " + randomInt());
        status.setColor("Color " + randomInt());
        status.setProgress(randomInt(100));
        return status;
    }

    public static IssueType generateIssueType() {
        final IssueType issueType = new IssueType();
        issueType.setIssues(new ArrayList<>());
        Status status = generateStatus();
        issueType.addStatus(status);
        return issueType;
    }
}