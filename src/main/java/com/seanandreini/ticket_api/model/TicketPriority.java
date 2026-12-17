package com.seanandreini.ticket_api.model;

public enum TicketPriority {
    LOW(1),
    MEDIUM(2),
    HIGH(3);

    private final int value;

    TicketPriority(int value) {
      this.value = value;
    }

    public int getValue() {
      return value;
    }
}
