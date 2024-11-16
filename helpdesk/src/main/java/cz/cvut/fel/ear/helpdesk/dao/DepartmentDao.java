package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Department;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentDao extends BaseDao<Department> {

    public DepartmentDao() {
        super(Department.class);
    }

}
