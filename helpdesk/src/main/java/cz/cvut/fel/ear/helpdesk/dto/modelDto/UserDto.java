package cz.cvut.fel.ear.helpdesk.dto.modelDto;

import lombok.Getter;
import lombok.Setter;

/**
 * Represents a base Data Transfer Object (DTO) for user-related information.
 * This class contains common fields that are shared among different user types.
 */
@Getter
@Setter
public abstract class UserDto extends BaseDto {
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
}
