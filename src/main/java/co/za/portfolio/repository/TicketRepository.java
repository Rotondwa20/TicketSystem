
package co.za.portfolio.repository;

import co.za.portfolio.domain.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TicketRepository extends JpaRepository<Ticket, UUID> {

    Optional<Ticket> findByTicketReference(int ticketReference);

    List<Ticket> findByUser_UserID(UUID userID);

    boolean existsByTicketReference(int ticketReference);
}
