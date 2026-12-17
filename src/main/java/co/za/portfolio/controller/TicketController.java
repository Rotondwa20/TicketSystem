
package co.za.portfolio.controller;

import co.za.portfolio.dto.ticket.CreateTicketRequest;
import co.za.portfolio.dto.ticket.TicketResponse;
import co.za.portfolio.dto.ticket.UpdateTicketRequest;
import co.za.portfolio.service.TicketService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    // CREATE TICKET
    @PostMapping
    public ResponseEntity<TicketResponse> createTicket(
            @RequestBody CreateTicketRequest request) {

        TicketResponse response = ticketService.createTicket(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET TICKET BY UUID
    @GetMapping("/{ticketId}")
    public ResponseEntity<TicketResponse> getTicketById(
            @PathVariable UUID ticketId) {

        TicketResponse response =
                ticketService.getTicketById(ticketId);

        return ResponseEntity.ok(response);
    }

    // GET TICKET BY REFERENCE
    @GetMapping("/reference/{ticketReference}")
    public ResponseEntity<TicketResponse> getTicketByReference(
            @PathVariable int ticketReference) {

        TicketResponse response =
                ticketService.getTicketByReference(ticketReference);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{ticketID}")
    public ResponseEntity<TicketResponse> updateTicket(
            @PathVariable UUID ticketID,
            @RequestBody UpdateTicketRequest request) {

        TicketResponse response =
                ticketService.updateTicket(ticketID, request);

        return ResponseEntity.ok(response);
    }

    // GET TICKETS BY AGENT ID
    @GetMapping("/agent/{userId}")
    public ResponseEntity<List<TicketResponse>> getTicketsByAgent(
            @PathVariable UUID userId) {

        List<TicketResponse> tickets =
                ticketService.getTicketsByAgent(userId);

        return ResponseEntity.ok(tickets);
    }
}
