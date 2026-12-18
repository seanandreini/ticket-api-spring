package com.seanandreini.ticket_api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.seanandreini.ticket_api.dto.CreateTicketRequest;
import com.seanandreini.ticket_api.service.TicketService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class TicketController {

  private final TicketService ticketService;

  public TicketController(TicketService ticketService) {
    this.ticketService = ticketService;
  }

  @PostMapping("/createTicket")
  public void createTicket(@RequestBody CreateTicketRequest ticketRequest) {
      ticketService.createTicket(ticketRequest);
  }
  
}
