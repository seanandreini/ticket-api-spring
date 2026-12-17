package com.seanandreini.ticket_api.dto;

import com.seanandreini.ticket_api.model.TicketPriority;

public record CreateTicketRequest(String title, String description, TicketPriority priority) {

}
