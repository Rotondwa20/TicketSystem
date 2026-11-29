
package co.za.portfolio.dto.ticket;

import co.za.portfolio.domain.Catergory;
import co.za.portfolio.domain.Priority;
import co.za.portfolio.domain.TicketStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class CreateTicketRequest {

        private String ticketTitle;
        private String ticketDescription;

        private TicketStatus ticketStatus;
        private Priority ticketPriority;
        private Catergory ticketCategory;

        private UUID userId;
        private UUID customerId;
}
