package cz.cvut.fel.ear.helpdesk.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
@NamedQueries({
        @NamedQuery(name = "Issue.getIssuesByCustomerId", query = "SELECT i FROM Issue i WHERE i.customer.id = :id ORDER BY i.createdAt DESC"),
})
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
    public void addIssueAssignment(IssueAssignment ia){issueAssignments.add(ia);}
    public void removeIssueAssignment(IssueAssignment ia){issueAssignments.remove(ia);
    }
}