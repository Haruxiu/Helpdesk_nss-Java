package cz.cvut.fel.ear.helpdesk.dto.IssueUpdate;

import cz.cvut.fel.ear.helpdesk.dto.modelDto.BaseDto;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class IssueUpdateResponse extends BaseDto {
    private String description;
    private String name;
    private String statusName;
    private Integer statusProgress;
    private Integer timeSpent;
    private OffsetDateTime updateAt;
    private String authorUsername;
}
