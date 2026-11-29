package co.za.portfolio.dto.user;

import co.za.portfolio.domain.UsersRoles;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private UUID userID;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private UsersRoles userRoles;
}
