package cz.cvut.fel.ear.helpdesk.dto;

import cz.cvut.fel.ear.helpdesk.entities.Status;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class IssueTypeRequest {
    private List<Status> statuses = new ArrayList<>();

}
