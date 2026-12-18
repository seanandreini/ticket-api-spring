package com.seanandreini.ticket_api;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.seanandreini.ticket_api.dto.CreateTicketRequest;
import com.seanandreini.ticket_api.dto.TicketResponse;
import com.seanandreini.ticket_api.repository.TicketRepository;
import com.seanandreini.ticket_api.service.TicketService;

import net.bytebuddy.asm.Advice.Argument;

import com.seanandreini.ticket_api.model.Ticket;
import com.seanandreini.ticket_api.model.TicketPriority;

@ExtendWith(MockitoExtension.class)
public class TicketServiceTest {

  @Mock
  private TicketRepository ticketRepository;

  @InjectMocks
  private TicketService ticketService;

  private final CreateTicketRequest ticketRequest = 
    new CreateTicketRequest("broken printer", "printer returns error", TicketPriority.MEDIUM);
  

  @Test
  void testCreateTicket() {
    when(ticketRepository.save(any(Ticket.class))).thenAnswer(invocation -> invocation.getArgument(0));

    ticketService.createTicket(ticketRequest);
    ArgumentCaptor<Ticket> captor = ArgumentCaptor.forClass(Ticket.class);

    verify(ticketRepository).save(captor.capture());
    Ticket ticket = captor.getValue();

    assertThat(ticket.getTitle()).isEqualTo(ticketRequest.title());
    assertThat(ticket.getDescription()).isEqualTo(ticketRequest.description());
    assertThat(ticket.getPriority()).isEqualTo(ticketRequest.priority());
  }

  @Test
  void testGetAllTickets() {
    List<Ticket> mockTicketList = List.of(
      new Ticket("title1", "description1", TicketPriority.LOW),
      new Ticket("title2", "description2", TicketPriority.MEDIUM)
    );
    when(ticketRepository.findAll()).thenReturn(mockTicketList);

    List<TicketResponse> ticketResponseList = ticketService.getAllTickets();
    assertThat(ticketResponseList)
      .hasSize(2)
      .usingRecursiveFieldByFieldElementComparatorIgnoringFields("id")
      .containsExactly(
        new TicketResponse(0, "title1", "description1", TicketPriority.LOW),
        new TicketResponse(0, "title2", "description2", TicketPriority.MEDIUM)
      );
  }

}
