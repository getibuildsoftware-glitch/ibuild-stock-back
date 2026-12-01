package com.ibuildsoftware.stock.enun;

import lombok.Getter;

@Getter
public enum TicketPriority {

    CRITICAL("Critical"),
    HIGH("High"),
    LOW("Low"),
    MEDIUM("Medium");

    private final String description;

    TicketPriority(String description) {
        this.description = description;
    }

}
