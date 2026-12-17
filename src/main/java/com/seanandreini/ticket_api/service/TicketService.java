package com.seanandreini.ticket_api.service;

import org.springframework.stereotype.Service;

import com.seanandreini.ticket_api.dto.CreateTicketRequest;
import com.seanandreini.ticket_api.model.Ticket;
import com.seanandreini.ticket_api.repository.TicketRepository;

@Service
public class TicketService {
  private final TicketRepository ticketRepository;

  public TicketService(TicketRepository ticketRepository) {
    this.ticketRepository = ticketRepository;
  }

  public void createTicket(CreateTicketRequest ticketRequest) {
    Ticket ticket = new Ticket(ticketRequest.title(), ticketRequest.description(), ticketRequest.priority());
    ticketRepository.save(ticket);
  }
}
