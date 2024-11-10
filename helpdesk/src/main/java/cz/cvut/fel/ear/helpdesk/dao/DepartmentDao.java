package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.model.Department;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentDao extends BaseDao<Department> {

    public DepartmentDao() {
        super(Department.class);
    }

    // Add any specific methods for Department if needed
}
