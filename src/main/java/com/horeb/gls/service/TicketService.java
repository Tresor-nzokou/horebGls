package com.horeb.gls.service;

import java.util.List;
import java.util.Optional;

import com.horeb.gls.dto.TicketCountPerDayDTO;
import com.horeb.gls.dto.TicketDTO;
import com.horeb.gls.model.Ticket;


public interface TicketService {
	Ticket saveTicket(TicketDTO ticket);
    List<Ticket> getAllTickets();
    List<TicketCountPerDayDTO> countTicketsPerDayByAgenceServices(String agenceServicesId);
    Optional<Ticket> getTicketById(String id);
    Ticket updateTicket(String id, TicketDTO ticket);
    void deleteTicket(String id);
}
