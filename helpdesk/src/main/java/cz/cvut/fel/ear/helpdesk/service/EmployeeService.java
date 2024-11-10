package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.EmployeeDao;
import cz.cvut.fel.ear.helpdesk.model.Employee;
import cz.cvut.fel.ear.helpdesk.model.Role;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeDao employeeDao;

    public EmployeeService(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    @Transactional
    public void createEmployee(Employee employee) {
        employeeDao.persist(employee);
    }

    public Employee getEmployee(Long id) {
        return employeeDao.find(id);
    }

    public List<Employee> getAllEmployees() {
        return employeeDao.findAll();
    }

    @Transactional
    public Employee updateEmployee(Employee employee) {
        return employeeDao.update(employee);
    }

    @Transactional
    public void deleteEmployee(Employee employee) {
        employeeDao.remove(employee);
    }
}
