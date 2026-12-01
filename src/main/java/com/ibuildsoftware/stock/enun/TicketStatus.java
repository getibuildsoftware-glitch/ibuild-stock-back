package com.ibuildsoftware.stock.enun;

import lombok.Getter;

@Getter
public enum TicketStatus {

    CANCELLED("Cancelled"),
    CLOSED("Closed"),
    IN_DEVELOPMENT("In Development"),
    IN_PROGRESS("In Progress"),
    IN_TESTING("In Testing"),
    OPEN("Open"),
    RESOLVED("Resolved"),
    UNDER_REVIEW("Under Review"),
    WAITING_FOR_APPROVAL("Waiting for Approval"),
    WAITING_FOR_CUSTOMER("Waiting for Customer");

    private final String description;

    TicketStatus(String description) {
        this.description = description;
    }

}
