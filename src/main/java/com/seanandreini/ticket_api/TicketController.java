package com.seanandreini.ticket_api;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class TicketController {
  private static final List<Ticket> tickets = new CopyOnWriteArrayList<>();
  private final AtomicLong counter = new AtomicLong();
  
  @GetMapping("/tickets")
  public List<Ticket> getTickets() {
      return tickets;
  }

  @PostMapping("/tickets")
  public Ticket createTicket(@RequestBody CreateTicketRecord ticket) {
      System.out.println("Received ticket: " + ticket);
      Ticket newTicket = new Ticket(counter.incrementAndGet(), ticket.title(), ticket.description(), ticket.priority());
      tickets.add(newTicket);
      return newTicket;
  }
}
