package com.seanandreini.ticket_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.seanandreini.ticket_api.dto.CreateTicketRequest;
import com.seanandreini.ticket_api.dto.TicketResponse;
import com.seanandreini.ticket_api.model.Ticket;
import com.seanandreini.ticket_api.repository.TicketRepository;

@Service
public class TicketService {
  private final TicketRepository ticketRepository;

  public TicketService(TicketRepository ticketRepository) {
    this.ticketRepository = ticketRepository;
  }

  public List<TicketResponse> getAllTickets() {
    return ticketRepository.findAll()
      .stream()
      .map(ticket -> toTicketResponse(ticket))
      .collect(Collectors.toList());
  }

  public TicketResponse createTicket(CreateTicketRequest ticketRequest) {
    Ticket ticket = new Ticket(ticketRequest.title(), ticketRequest.description(), ticketRequest.priority());
    return toTicketResponse(ticketRepository.save(ticket));
  }

  private TicketResponse toTicketResponse(Ticket ticket) {
    return new TicketResponse(ticket.getId(), ticket.getTitle(), ticket.getDescription(), ticket.getPriority());
  }
}
