package com.horeb.gls.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.horeb.gls.dto.TicketDTO;
import com.horeb.gls.dto.TicketCountPerDayDTO;
import com.horeb.gls.model.Ticket;
import com.horeb.gls.service.TicketService;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // ===================== CRUD =====================

    @PostMapping
    public ResponseEntity<Ticket> createTicket(@RequestBody TicketDTO ticket) {
        return ResponseEntity.ok(ticketService.saveTicket(ticket));
    }

    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets() {
        return ResponseEntity.ok(ticketService.getAllTickets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable String id) {
        return ticketService.getTicketById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ticket> updateTicket(@PathVariable String id, @RequestBody TicketDTO ticket) {
        return ResponseEntity.ok(ticketService.updateTicket(id, ticket));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable String id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }

    // ===================== STATISTICS =====================

    @GetMapping("/count-per-day/{agenceServicesId}")
    public ResponseEntity<List<TicketCountPerDayDTO>> countTicketsPerDay(
            @PathVariable String agenceServicesId) {

        return ResponseEntity.ok(
            ticketService.countTicketsPerDayByAgenceServices(agenceServicesId)
        );
    }
}
    
