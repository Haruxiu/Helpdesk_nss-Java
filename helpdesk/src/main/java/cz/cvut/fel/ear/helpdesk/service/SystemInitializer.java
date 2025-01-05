package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dao.DepartmentDao;
import cz.cvut.fel.ear.helpdesk.dao.EmployeeDao;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Department;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Role;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;
import java.util.Random;

/**
 * Initializes the system with default users data
 * insert default customer, employee and manager to the database if not exists
 */
@Component
public class SystemInitializer {

    private static final Logger LOG = LoggerFactory.getLogger(SystemInitializer.class);

    /**
     * Default admin username
     */
    private static final String customerUsername = "customer";
    private static final String employeeUsername = "employee";
    private static final String managerUsername = "manager";

    private final CustomerDao customerDao;
    private final EmployeeDao employeeDao;
    private final DepartmentDao departmentDao;

    private final PlatformTransactionManager txManager;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public SystemInitializer(CustomerDao customerDao, EmployeeDao employeeDao, DepartmentDao departmentDao, PlatformTransactionManager txManager, PasswordEncoder passwordEncoder) {
        this.customerDao = customerDao;
        this.employeeDao = employeeDao;
        this.departmentDao = departmentDao;
        this.txManager = txManager;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Insert testing users to the database
     */
    @PostConstruct
    private void initSystem() {
        TransactionTemplate txTemplate = new TransactionTemplate(txManager);
        txTemplate.execute((status) -> {
            generateCustomer();
            generateEmployee();
            generateManager();
            return null;
        });
    }

    private static final Random RAND = new Random();

    private static int randomInt() {
        return RAND.nextInt();
    }

    private void generateCustomer() {
        if (customerDao.findByUsername(customerUsername).isEmpty()) {
            LOG.info("Generating default customer");
            Random random = new Random();
            StringBuilder numberString = new StringBuilder();
            for (int i = 0; i < 9; i++) {
                // generate phone number
                numberString.append(random.nextInt(10)); // Generates a number between 0 and 9
            }
            Customer customer = new Customer();
            customer.setUsername(customerUsername);
            customer.setPassword(passwordEncoder.encode("password"));
            customer.setFirstName("FirstName" + randomInt());
            customer.setLastName("LastName" + randomInt());
            customer.setAddress("Address " + randomInt());
            customer.setEmail("Username" + randomInt() + "@cvut.cz");
            customer.setPhoneNumber(numberString.toString());
            customerDao.persist(customer);
        }
    }

    private Department generateDepartment() {
        LOG.info("Generating default department");
        Random random = new Random();
        Department department = new Department();
        department.setName("Department" + randomInt());
        department.setDescription("Description" + randomInt());
        departmentDao.persist(department);
        return department;
    }

    private void generateEmployee() {
        if (employeeDao.findByUsername(employeeUsername).isEmpty()) {
            LOG.info("Generating default employee");
            List<Department> departments = departmentDao.findAll();
            if (departments.isEmpty()) {
                departments.add(generateDepartment());
            }
            departmentDao.persist(departments.get(0));
            Department department = departments.get(0);
            Random random = new Random();
            StringBuilder numberString = new StringBuilder();
            for (int i = 0; i < 9; i++) {
                // generate phone number
                numberString.append(random.nextInt(10)); // Generates a number between 0 and 9
            }

            Employee employee = new Employee();
            employee.setUsername(employeeUsername);
            employee.setPassword(passwordEncoder.encode("password"));
            employee.setFirstName("FirstName" + randomInt());
            employee.setLastName("LastName" + randomInt());
            employee.setAddress("Address " + randomInt());
            employee.setEmail("Username" + randomInt() + "@cvut.cz");
            employee.setPhoneNumber(numberString.toString());
            employee.setDepartment(department);
            employee.setRole(Role.NORMAL_EMPLOYEE);
            employeeDao.persist(employee);
        }

    }

    private void generateManager() {
        if (employeeDao.findByUsername(managerUsername).isEmpty()) {
            LOG.info("Generating default manager");
            Random random = new Random();
            StringBuilder numberString = new StringBuilder();
            for (int i = 0; i < 9; i++) {
                // generate phone number
                numberString.append(random.nextInt(10)); // Generates a number between 0 and 9
            }

            Employee employee = new Employee();
            employee.setUsername(managerUsername);
            employee.setPassword(passwordEncoder.encode("password"));
            employee.setFirstName("FirstName" + randomInt());
            employee.setLastName("LastName" + randomInt());
            employee.setAddress("Address " + randomInt());
            employee.setEmail("Username" + randomInt() + "@cvut.cz");
            employee.setPhoneNumber(numberString.toString());
            employee.setRole(Role.MANAGER);
            employeeDao.persist(employee);
        }
    }

}
