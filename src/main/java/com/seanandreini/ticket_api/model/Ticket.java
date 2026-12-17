package com.seanandreini.ticket_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tickets")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private TicketPriority priority;

    protected Ticket() {

    }

    public Ticket(String title, String description, TicketPriority priority) {
      this.title = title;
      this.description = description;
      this.priority = priority;
    }

    public Ticket(long id, String title, String description, TicketPriority priority) {
      this.id = id;
      this.title = title;
      this.description = description;
      this.priority = priority;
    }

    public long getId() {
      return id;
    }
    public String getTitle() {
      return title;
    }
    public void setTitle(String title) {
      this.title = title;
    }
    public String getDescription() {
      return description;
    }
    public void setDescription(String description) {
      this.description = description;
    }
    public TicketPriority getPriority() {
      return priority;
    }
    public void setPriority(TicketPriority priority) {
      this.priority = priority;
    }
}
