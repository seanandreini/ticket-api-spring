package com.seanandreini.ticket_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seanandreini.ticket_api.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long>{

}
