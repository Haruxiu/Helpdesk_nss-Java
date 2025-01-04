package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Department;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import jakarta.persistence.NoResultException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeDao extends BaseDao<Employee> {

    public EmployeeDao() {
        super(Employee.class);
    }

    public List<Employee> findEmployeesByIssue(Long issueId) {
        return em.createNamedQuery("Employee.findByIssue", Employee.class)
                .setParameter("issueId", issueId)
                .getResultList();
    }

    public Optional<Employee> findByUsername(String username) {
        try {
            Employee employee = em.createNamedQuery("Employee.findByUsername", Employee.class)
                    .setParameter("username", username)
                    .getSingleResult();
            return Optional.of(employee);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }



    public List<Employee> findEmployeesByDepartment(Department department) {
        return em.createQuery(
                        "SELECT e FROM Employee e WHERE e.department = :department", Employee.class)
                .setParameter("department", department)
                .getResultList();
    }

    public List<Employee> findAllEmployees() {
        return em.createQuery("SELECT e FROM Employee e", Employee.class)
                .getResultList();
    }

}
