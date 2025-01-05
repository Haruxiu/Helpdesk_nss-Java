package cz.cvut.fel.ear.helpdesk.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "issue_type")
public class IssueType {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    @OneToMany(mappedBy = "issueType")
    private List<Issue> issues = new ArrayList<>();

    @OneToMany(mappedBy = "issueType", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("progress ASC")
    private List<Status> statuses = new ArrayList<>();

    public void addStatus(Status status) {
        status.setIssueType(this);
        statuses.add(status);
    }

    public void removeStatus(Status status) {
        statuses.remove(status);
    }

    public boolean existStatus(Status status) {
        for (Status value : statuses) {
            if (value.getId().equals(status.getId())) {
                return true;
            }
        }
        return false;
    }
}