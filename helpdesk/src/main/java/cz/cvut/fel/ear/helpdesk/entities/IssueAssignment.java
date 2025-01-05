package cz.cvut.fel.ear.helpdesk.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "issue_assignment")
public class IssueAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "assign_at", nullable = false)
    private OffsetDateTime assignAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "issue_id", nullable = false)
    private Issue issue;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "assign_by_manager", nullable = false)
    private Employee assignByManager;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "assign_to_employee", nullable = false)
    private Employee assignToEmployee;

    @OneToMany(mappedBy = "issueAssignment", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<IssueUpdate> issueUpdates = new ArrayList<>();

    public void addIssueUpdate(IssueUpdate iu) {
        issueUpdates.add(iu);
        iu.setIssueAssignment(this);
    }

    public void removeIssueUpdate(IssueUpdate iu) {
        issueUpdates.remove(iu);
        iu.setIssueAssignment(null);
    }
}