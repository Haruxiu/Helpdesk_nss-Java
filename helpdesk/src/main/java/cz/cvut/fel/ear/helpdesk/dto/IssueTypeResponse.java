package cz.cvut.fel.ear.helpdesk.dto;

import cz.cvut.fel.ear.helpdesk.dto.modelDto.BaseDto;
import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

/**
 * Represents a REST response on GET request containing issue type information.
 */
@Getter
@Setter
@NoArgsConstructor
public class IssueTypeResponse extends BaseDto implements Serializable {
    private Long id;
    private List<StatusResponse> statuses;

    public IssueTypeResponse(IssueType issueType) {
        this.id = issueType.getId();
        this.statuses = issueType.getStatuses().stream()
                .map(StatusResponse::new)
                .toList();
    }
}
