
package co.za.portfolio.service;

import co.za.portfolio.domain.*;
import co.za.portfolio.dto.ticket.CreateTicketRequest;
import co.za.portfolio.dto.ticket.TicketResponse;
import co.za.portfolio.dto.ticket.UpdateTicketRequest;
import co.za.portfolio.repository.TicketRepository;
import co.za.portfolio.repository.UsersRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
@Transactional
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UsersRepository userRepository;
    private final CustomerService customerService;

    // CREATE TICKET
    public TicketResponse createTicket(CreateTicketRequest request) {


        Users user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));


        if (user.getUserRoles() != UsersRoles.AGENT) {
            throw new IllegalArgumentException(
                    "Tickets can only be assigned to agents"
            );
        }

        // Find the customer
        Customer customer = customerService.getCustomerById(
                request.getCustomerId()
        );

        LocalDateTime now = LocalDateTime.now();

        // Generate a unique ticket reference
        int ticketReference = generateTicketReference();

        // Create ticket
        Ticket ticket = Ticket.builder()
                .ticketTitle(request.getTicketTitle())
                .ticketDescription(request.getTicketDescription())
                .ticketCreatedDate(now)
                .ticketUpdatedDate(now)
                .ticketStatus(request.getTicketStatus())
                .ticketPriority(request.getTicketPriority())
                .ticketCategory(request.getTicketCategory())
                .ticketReference(ticketReference)
                .customer(customer)
                .user(user)
                .build();

        // Save ticket
        Ticket savedTicket = ticketRepository.save(ticket);

        return mapToResponse(savedTicket);
    }

    // GET TICKET BY UUID
    public TicketResponse getTicketById(UUID ticketID) {

        Ticket ticket = ticketRepository.findById(ticketID)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Ticket not found with ID: " + ticketID
                        ));

        return mapToResponse(ticket);
    }

    // GET TICKET BY REFERENCE
    public TicketResponse getTicketByReference(int ticketReference) {

        Ticket ticket = ticketRepository
                .findByTicketReference(ticketReference)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Ticket not found with reference: "
                                        + ticketReference
                        ));

        return mapToResponse(ticket);
    }


    // UPDATE TICKET
    public TicketResponse updateTicket(
            UUID ticketID,
            UpdateTicketRequest request) {

        // Find existing ticket
        Ticket ticket = ticketRepository.findById(ticketID)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Ticket not found with ID: " + ticketID
                        ));

        // Update description if provided
        if (request.getTicketDescription() != null) {
            ticket.setTicketDescription(
                    request.getTicketDescription()
            );
        }

        // Update status if provided
        if (request.getTicketStatus() != null) {
            ticket.setTicketStatus(
                    request.getTicketStatus()
            );
        }

        // Automatically update the date
        ticket.setTicketUpdatedDate(LocalDateTime.now());

        // Save updated ticket
        Ticket updatedTicket = ticketRepository.save(ticket);

        // Return updated ticket response
        return mapToResponse(updatedTicket);
    }


    // GET ALL TICKETS ASSIGNED TO AN AGENT
    public List<TicketResponse> getTicketsByAgent(UUID userID) {

        Users agent = userRepository.findById(userID)
                .orElseThrow(() ->
                        new IllegalArgumentException("Agent not found"));

        if (agent.getUserRoles() != UsersRoles.AGENT) {
            throw new IllegalArgumentException(
                    "The selected user is not an agent"
            );
        }

        return ticketRepository.findByUser_UserID(userID)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GENERATE UNIQUE TICKET REFERENCE
    private int generateTicketReference() {

        int reference;

        do {
            reference = ThreadLocalRandom.current()
                    .nextInt(100000, 1000000);

        } while (ticketRepository.existsByTicketReference(reference));

        return reference;
    }

    // MAP TICKET ENTITY TO TICKET RESPONSE
    private TicketResponse mapToResponse(Ticket ticket) {

        return TicketResponse.builder()
                .ticketId(ticket.getTicketID())
                .ticketReference(ticket.getTicketReference())
                .ticketTitle(ticket.getTicketTitle())
                .ticketDescription(ticket.getTicketDescription())
                .ticketCreatedDate(ticket.getTicketCreatedDate())
                .ticketUpdatedDate(ticket.getTicketUpdatedDate())
                .ticketStatus(ticket.getTicketStatus())
                .ticketPriority(ticket.getTicketPriority())
                .ticketCategory(ticket.getTicketCategory())
                .customer(ticket.getCustomer())
                .user(ticket.getUser())
                .build();
    }
}
