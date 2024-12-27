package cz.cvut.fel.ear.helpdesk.dto;

import cz.cvut.fel.ear.helpdesk.entities.Status;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class IssueTypeRequest {
    private List<Status> statuses = new ArrayList<>();

}
