package cz.cvut.fel.ear.helpdesk.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "issue")
public class Issue {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "deadline")
    private OffsetDateTime deadline;

    @Column(name = "description", nullable = false, length = Integer.MAX_VALUE)
    private String description;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "priority")
    private Integer priority;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_status_id")
    private Status currentStatus;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @OneToMany(mappedBy = "issue", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private Set<Comment> comments = new LinkedHashSet<>();

    @OneToMany(mappedBy = "issue", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private Set<Reaction> reactions = new LinkedHashSet<>();

    @OneToMany(mappedBy = "issue", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private Set<IssueAssignment> issueAssignments = new LinkedHashSet<>();

    @OneToMany(mappedBy = "issue")
    private Set<IssueType> issueTypes = new LinkedHashSet<>();

    public void addComment(Comment c){
        comments.add(c);
    }
    public void removeComment(Comment c){
        comments.remove(c);
    }
    public void addReaction(Reaction r){
        reactions.add(r);
    }
    public void removeReaction(Reaction r){
        reactions.remove(r);
    }
    public void addIssueType(IssueType it){
        issueTypes.add(it);
    }
    public void removeIssueType(IssueType it){
        issueTypes.remove(it);
    }
    public void addIssueAssignment(IssueAssignment ia){
        issueAssignments.add(ia);
    }
    public void removeIssueAssignment(IssueAssignment ia){
        issueAssignments.remove(ia);
    }
}