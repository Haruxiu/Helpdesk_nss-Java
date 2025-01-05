package cz.cvut.fel.ear.helpdesk.dto;

import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StatusResponse {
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
