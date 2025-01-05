package cz.cvut.fel.ear.helpdesk.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@NamedQueries({
        @NamedQuery(name = "Issue.getIssuesByCustomerId", query = "SELECT i FROM Issue i WHERE i.customer.id = :id ORDER BY i.createdAt DESC"),

})
@NamedNativeQuery(
        name = "Issue.findAllIssueUpdatesOrderByUpdateAt",
        query = """
                 SELECT
                    iu.description,
                    iu.name,
                    s.name AS statusName,
                    s.progress AS statusProgress,
                    iu.time_spent AS timeSpent,
                    iu.update_at AS updateAt,
                    u.username AS authorUsername
                FROM issue_update iu
                         JOIN issue_assignment ia ON iu.issue_assignment_id = ia.id
                        JOIN issue i ON ia.issue_id = i.id
                         JOIN status s ON iu.status_id = s.id
                         JOIN employee e ON ia.assign_to_employee = e.id
                        JOIN "user" u ON e.id = u.id
                WHERE i.id = :issueId
                ORDER BY iu.update_at DESC
                 """,
        resultSetMapping = "IssueUpdateResponseMapping"
)
@Getter
@Setter
@Table(name = "issue")
public class Issue {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt; // set when created

    @Column(name = "deadline")
    private OffsetDateTime deadline; // set by manager

    @Column(name = "description", nullable = false, length = Integer.MAX_VALUE)
    private String description;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "priority")
    private Integer priority; // set by manager

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_status_id")
    private Status currentStatus; // start status in issueType when created

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "issue_type_id")
    private IssueType issueType; // set by manager

    @OneToMany(mappedBy = "issue", cascade = CascadeType.REMOVE, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Comment> comments = new ArrayList<>();

    @OneToMany(mappedBy = "issue", cascade = CascadeType.REMOVE, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Reaction> reactions = new ArrayList<>();

    @OneToMany(mappedBy = "issue", cascade = CascadeType.REMOVE, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<IssueAssignment> issueAssignments = new ArrayList<>();


    public void addComment(Comment c) {
        comments.add(c);
    }

    public void removeComment(Comment c) {
        comments.remove(c);
    }

    public void addReaction(Reaction r) {
        reactions.add(r);
    }

    public void removeReaction(Reaction r) {
        reactions.remove(r);
    }

    public void addIssueAssignment(IssueAssignment ia) {
        issueAssignments.add(ia);
    }

    public void removeIssueAssignment(IssueAssignment ia) {
        issueAssignments.remove(ia);
    }

    public boolean isResolved() {
        return currentStatus.getProgress() == 100;
    }
}