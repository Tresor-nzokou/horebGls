package com.horeb.gls.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.horeb.gls.dto.TicketCountPerDayDTO;
import com.horeb.gls.dto.TicketDTO;
import com.horeb.gls.enumeration.EnumProject;
import com.horeb.gls.model.AgenceServices;
import com.horeb.gls.model.Client;
import com.horeb.gls.model.Ticket;
import com.horeb.gls.repository.AgenceServicesRepository;
import com.horeb.gls.repository.ClientRepository;
import com.horeb.gls.repository.TicketRepository;
import com.horeb.gls.service.TicketService;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final ClientRepository clientRepository;
    private final AgenceServicesRepository agenceServicesRepository;

    public TicketServiceImpl(TicketRepository ticketRepository,
                             ClientRepository clientRepository,
                             AgenceServicesRepository agenceServicesRepository) {
        this.ticketRepository = ticketRepository;
        this.clientRepository = clientRepository;
        this.agenceServicesRepository = agenceServicesRepository;
    }

    @Override
    public Ticket saveTicket(TicketDTO dto) {
        Ticket ticket = new Ticket();

        ticket.setTicketId(UUID.randomUUID().toString());
        ticket.setDateCreation(LocalDateTime.now());
        ticket.setDateModification(null);

        ticket.setNom(dto.getNom());
        ticket.setNumeroTicket(dto.getNumeroTicket()); // String
        ticket.setDateEmission(dto.getDateEmission());
        ticket.setStatus(dto.getStatus());
        ticket.setPriorite(dto.getPriorite());
        ticket.setTempsAttenteEstime(dto.getTempsAttenteEstime());
        ticket.setStatusBd(EnumProject.Business_Status_StateDb_Create.toString());

        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() ->
                        new RuntimeException("Client not found with id: " + dto.getClientId()));

        AgenceServices agenceServices = agenceServicesRepository.findById(dto.getAgenceServicesId())
                .orElseThrow(() ->
                        new RuntimeException("AgenceServices not found with id: " + dto.getAgenceServicesId()));

        ticket.setClient(client);
        ticket.setAgenceServices(agenceServices);

        return ticketRepository.save(ticket);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    @Override
    public Optional<Ticket> getTicketById(String id) {
        return ticketRepository.findById(id);
    }

    @Override
    public Ticket updateTicket(String id, TicketDTO dto) {
        return ticketRepository.findById(id)
                .map(existingTicket -> {

                    existingTicket.setNom(dto.getNom());
                    existingTicket.setNumeroTicket(dto.getNumeroTicket()); // String
                    existingTicket.setDateEmission(dto.getDateEmission());
                    existingTicket.setStatus(dto.getStatus());
                    existingTicket.setPriorite(dto.getPriorite());
                    existingTicket.setTempsAttenteEstime(dto.getTempsAttenteEstime());
                    existingTicket.setDateModification(LocalDateTime.now());
                    existingTicket.setStatusBd(EnumProject.Business_Status_StateDb_Update.toString());

                    Client client = clientRepository.findById(dto.getClientId())
                            .orElseThrow(() ->
                                    new RuntimeException("Client not found with id: " + dto.getClientId()));

                    AgenceServices agenceServices = agenceServicesRepository.findById(dto.getAgenceServicesId())
                            .orElseThrow(() ->
                                    new RuntimeException("AgenceServices not found with id: " + dto.getAgenceServicesId()));

                    existingTicket.setClient(client);
                    existingTicket.setAgenceServices(agenceServices);

                    return ticketRepository.save(existingTicket);
                })
                .orElseThrow(() ->
                        new RuntimeException("Ticket not found with id: " + id));
    }

    @Override
    public void deleteTicket(String id) {
        if (!ticketRepository.existsById(id)) {
            throw new RuntimeException("Ticket not found with id: " + id);
        }
        ticketRepository.deleteById(id);
    }

    @Override
    public List<TicketCountPerDayDTO> countTicketsPerDayByAgenceServices(String agenceServicesId) {
        return ticketRepository.countTicketsPerDayByAgenceServices(agenceServicesId);
    }
}
