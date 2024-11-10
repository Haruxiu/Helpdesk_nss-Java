package cz.cvut.fel.ear.helpdesk.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "\"Issue_assignment\"")
@NamedQueries({
        @NamedQuery(name = "IssueAssignment.findByIssue",
                query = "SELECT ia.assignTo FROM IssueAssignment AS ia WHERE ia.issue.id = :issueId")
})
public class IssueAssignment extends AbstractEntity{
    @Column(name = "assign_at", nullable = false)
    private OffsetDateTime assignAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "issue_id", nullable = false)
    private Issue issue;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "assign_by", nullable = false)
    private Employee assignBy;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "assign_to", nullable = false)
    private Employee assignTo;

    @OneToMany(cascade = CascadeType.MERGE, orphanRemoval = true)
    @JoinColumn(name = "issue_update_id")
    private List<IssueUpdate> issueUpdates;
}