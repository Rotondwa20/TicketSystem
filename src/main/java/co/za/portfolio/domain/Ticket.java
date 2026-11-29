
package co.za.portfolio.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Getter
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID ticketID;

    private String ticketTitle;
    private String ticketDescription;

    private LocalDateTime ticketCreatedDate;
    private LocalDateTime ticketUpdatedDate;

    @Enumerated(EnumType.STRING)
    private TicketStatus ticketStatus;

    @Enumerated(EnumType.STRING)
    private Priority ticketPriority;

    @Enumerated(EnumType.STRING)
    private Catergory ticketCategory;

    @Column(unique = true, nullable = false)
    private int ticketReference;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;

    public void setTicketTitle(String ticketTitle) {
        this.ticketTitle = ticketTitle;
    }

    public void setTicketDescription(String ticketDescription) {
        this.ticketDescription = ticketDescription;
    }

    public void setTicketCreatedDate(LocalDateTime ticketCreatedDate) {
        this.ticketCreatedDate = ticketCreatedDate;
    }

    public void setTicketUpdatedDate(LocalDateTime ticketUpdatedDate) {
        this.ticketUpdatedDate = ticketUpdatedDate;
    }

    public void setTicketStatus(TicketStatus ticketStatus) {
        this.ticketStatus = ticketStatus;
    }

    public void setTicketPriority(Priority ticketPriority) {
        this.ticketPriority = ticketPriority;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public void setTicketReference(int ticketReference) {
        this.ticketReference = ticketReference;
    }
}
