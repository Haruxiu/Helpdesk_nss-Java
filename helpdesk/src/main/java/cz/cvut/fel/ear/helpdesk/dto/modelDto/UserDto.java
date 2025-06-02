package cz.cvut.fel.ear.helpdesk.dto.modelDto;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public abstract class UserDto extends BaseDto {
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
}
