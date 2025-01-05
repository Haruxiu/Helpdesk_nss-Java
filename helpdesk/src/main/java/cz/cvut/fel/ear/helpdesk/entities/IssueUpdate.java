package cz.cvut.fel.ear.helpdesk.entities;

import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@SqlResultSetMapping(
        name = "IssueUpdateResponseMapping",
        classes = @ConstructorResult(
                targetClass = IssueUpdateResponse.class,
                columns = {
                        @ColumnResult(name = "description", type = String.class),
                        @ColumnResult(name = "name", type = String.class),
                        @ColumnResult(name = "statusName", type = String.class),
                        @ColumnResult(name = "statusProgress", type = Integer.class),
                        @ColumnResult(name = "timeSpent", type = Integer.class),
                        @ColumnResult(name = "updateAt", type = OffsetDateTime.class),
                        @ColumnResult(name = "authorUsername", type = String.class)
                }
        )
)

@Table(name = "issue_update")
public class IssueUpdate {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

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