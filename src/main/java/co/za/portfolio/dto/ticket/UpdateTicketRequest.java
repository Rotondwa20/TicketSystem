package co.za.portfolio.dto.ticket;

import co.za.portfolio.domain.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class UpdateTicketRequest {


    private String ticketDescription;
    private TicketStatus ticketStatus;

}
