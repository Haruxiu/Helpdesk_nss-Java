package cz.cvut.fel.ear.helpdesk.dto;

import cz.cvut.fel.ear.helpdesk.dto.modelDto.BaseDto;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * Represents a REST response from GET request containing status information.
 */
@Getter
@Setter
@NoArgsConstructor
public class StatusResponse extends BaseDto implements Serializable {
    private Long id;
    private String color;
    private String name;
    private Integer progress;

    public StatusResponse(Status status) {
        this.id = status.getId();
        this.color = status.getColor();
        this.name = status.getName();
        this.progress = status.getProgress();
    }
}
