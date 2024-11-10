package cz.cvut.fel.ear.helpdesk.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "\"Employee\"")
public class Employee extends AbstractEntity{
    @Column(name = "role", nullable = false)
    private Role role;

    @Column(name = "year_of_experience")
    private Integer yearOfExperience;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(cascade = CascadeType.MERGE, orphanRemoval = true)
    @JoinColumn(name = "issue_asignment_id")
    private List<IssueAssignment> issueAssignments;
    public boolean isManager(){
        if (getRole() == Role.MANAGER){
            return false;
        }
        return true;
    }
}