package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.model.Employee;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDao extends BaseDao<Employee> {

    public EmployeeDao() {
        super(Employee.class);
    }

    // Add any specific methods for Employee if needed
}
