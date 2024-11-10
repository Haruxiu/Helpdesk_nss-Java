package cz.cvut.fel.ear.helpdesk.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "\"Issue_update\"")
public class IssueUpdate extends AbstractEntity {
    @Column(name = "description", length = Integer.MAX_VALUE)
    private String description;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "status_id", nullable = false)
    private Status status;

    @Column(name = "time_spent")
    private Integer timeSpent;

    @Column(name = "update_at", nullable = false)
    private OffsetDateTime updateAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "issue_assignment_id", nullable = false)
    private IssueAssignment issueAssignment;

}