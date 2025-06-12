package cz.cvut.fel.ear.helpdesk.dto.modelDto;

import cz.cvut.fel.ear.helpdesk.entities.Comment;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * Represents DTO containing comment information.
 */
@NoArgsConstructor
@Getter
@Setter
public class CommentDto extends BaseDto implements Serializable {
    private String text;
    private Long customerId;
    private String customerUsername;
    private Long issueId;
    private String issueName;
    private Boolean isPositive;

    public CommentDto(Comment comment) {
        this.text = comment.getText();
        this.customerId = comment.getCustomer().getId();
        this.customerUsername = comment.getCustomer().getUsername();
        this.issueId = comment.getIssue().getId();
        this.issueName = comment.getIssue().getName();
        this.isPositive = comment.getIsPositive();

        setCreatedAt(comment.getCreatedAt());
        setId(comment.getId());
    }
}
