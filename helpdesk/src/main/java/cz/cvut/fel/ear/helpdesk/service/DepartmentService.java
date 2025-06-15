package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.entities.Department;

import java.util.List;

public interface DepartmentService {
    /**
     * Retrieves all departments from the database.
     *
     * @return a list of all departments
     */
    List<Department> getAllDepartments();
}
