package com.ibuildsoftware.stock.enun;

import lombok.Getter;

@Getter
public enum TicketType {

    ACCESS_PERMISSION("Access Permission"),
    BUG("Bug"),
    CONSULTING("Consulting"),
    FINANCIAL("Financial"),
    IMPROVEMENT("Improvement"),
    INCIDENT("Incident"),
    INFRASTRUCTURE("Infrastructure"),
    INTEGRATION("Integration"),
    NEW_FEATURE("New Feature"),
    QUESTION("Question"),
    REGISTRATION("Registration"),
    SUPPORT("Support"),
    TRAINING("Training");

    private final String description;

    TicketType(String description) {
        this.description = description;
    }

}
