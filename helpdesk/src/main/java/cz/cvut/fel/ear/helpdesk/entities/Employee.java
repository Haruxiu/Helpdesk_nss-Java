package cz.cvut.fel.ear.helpdesk.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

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
    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(name = "year_of_experience")
    private Integer yearOfExperience;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "department_id")
    private Department department;

    @OneToMany(mappedBy = "assignByManager", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<IssueAssignment> issueAssignmentsAssignedByManager = new ArrayList<>();

    @OneToMany(mappedBy = "assignToEmployee", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<IssueAssignment> issueAssignmentsAssignedToEmployee = new ArrayList<>();

    /**
     * Adds an IssueAssignment to the list of assignments this employee has assigned by manager.
     *
     * @param ia IssueAssignment to add
     */
    public void addAssignmentAssignByManager(IssueAssignment ia) {
        issueAssignmentsAssignedByManager.add(ia);
        ia.setAssignByManager(this);
    }

    /**
     * Removes an IssueAssignment from the list of assignments this employee has assigned by manager.
     *
     * @param ia IssueAssignment to remove
     */
    public void removeAssignmentAssignByManager(IssueAssignment ia) {
        issueAssignmentsAssignedByManager.remove(ia);
        ia.setAssignByManager(null);
    }

    /**
     * Adds an IssueAssignment to the list of assignments assigned to this employee.
     *
     * @param ia IssueAssignment to add
     */
    public void addAssignmentAssignToEmployee(IssueAssignment ia) {
        issueAssignmentsAssignedToEmployee.add(ia);
        ia.setAssignToEmployee(this);
    }

    /**
     * Removes an IssueAssignment from the list of assignments assigned to this employee.
     *
     * @param ia IssueAssignment to remove
     */
    public void removeAssignmentAssignToEmployee(IssueAssignment ia) {
        issueAssignmentsAssignedToEmployee.remove(ia);
        ia.setAssignToEmployee(null);
    }
}