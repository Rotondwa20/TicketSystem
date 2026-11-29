package co.za.portfolio.dto.customer;

import co.za.portfolio.domain.UsersRoles;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class CustomerResponse {

        private String name;
        private String email;
        private String phoneNumber;



}
