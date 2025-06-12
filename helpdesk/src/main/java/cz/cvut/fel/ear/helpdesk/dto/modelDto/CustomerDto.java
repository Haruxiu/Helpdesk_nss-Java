package cz.cvut.fel.ear.helpdesk.dto.modelDto;

import cz.cvut.fel.ear.helpdesk.entities.Comment;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.Reaction;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

import static java.util.stream.Collectors.toList;

/**
 * Represent returned from GET request to retrieve customer information.
 */
@NoArgsConstructor
@Getter
@Setter
public class CustomerDto extends UserDto {

    private List<Long> issueIds;
    private List<Long> commentIds;
    private List<Long> reactionsIds;

    public CustomerDto(Customer customer) {
        this.issueIds = customer.getIssues().stream()
                .map(Issue::getId)
                .collect(toList());

        this.commentIds = customer.getComments().stream()
                .map(Comment::getId)
                .collect(toList());
        this.reactionsIds = customer.getReactions().stream()
                .map(Reaction::getId)
                .collect(toList());

        setId(customer.getId());
        setFirstName(customer.getFirstName());
        setLastName(customer.getLastName());
        setPhoneNumber(customer.getPhoneNumber());
        setEmail(customer.getEmail());
        setUsername(customer.getUsername());
    }
}
