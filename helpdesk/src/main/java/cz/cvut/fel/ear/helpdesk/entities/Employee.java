package cz.cvut.fel.ear.helpdesk.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "employee")
@DiscriminatorValue("employee")
@NamedQueries({
        @NamedQuery(name = "Employee.findByUsername", query = "SELECT emp FROM Employee emp WHERE emp.username = :username")
})
public class Employee extends User {
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE)
//    @Column(name = "id", nullable = false)
//    private Long id;

//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "user_id", nullable = false)
//    private User user;

    @Column(name = "role", nullable = false, length = 50)
    private Role role;

    @Column(name = "year_of_experience")
    private Integer yearOfExperience;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @OneToMany(mappedBy = "assignByManager")
    private List<IssueAssignment> issueAssignmentsAssignedByManager = new ArrayList<>();
    @OneToMany(mappedBy = "assignToEmployee")
    private List<IssueAssignment> issueAssignmentsAssignedToEmployee = new ArrayList<>();

    public void addAssignmentAssignByManager(IssueAssignment ia){
        issueAssignmentsAssignedToEmployee.add(ia);
    }
    public void removeAssignmentAssignByManager(IssueAssignment ia){
        issueAssignmentsAssignedByManager.remove(ia);
    }
    public void removeAssignmentAssignToEmployee(IssueAssignment ia){
        issueAssignmentsAssignedToEmployee.remove(ia);
    }
    public void addAssignmentAssignToEmployee(IssueAssignment ia){
        issueAssignmentsAssignedToEmployee.add(ia);
    }

}