package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.DepartmentDao;
import cz.cvut.fel.ear.helpdesk.entities.Department;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentDao departmentDao;

    public DepartmentService(DepartmentDao departmentDao) {
        this.departmentDao = departmentDao;
    }

    @Transactional
    public void createDepartment(Department department) {
        departmentDao.persist(department);
    }

    public Department getDepartment(Integer id) {
        return departmentDao.find(id);
    }

    public List<Department> getAllDepartments() {
        return departmentDao.findAll();
    }

    @Transactional
    public Department updateDepartment(Department department) {
        return departmentDao.update(department);
    }

    @Transactional
    public void deleteDepartment(Department department) {
        departmentDao.remove(department);
    }
}
