package com.ibuildsoftware.stock.model;

import com.ibuildsoftware.stock.enun.TicketType;
import com.ibuildsoftware.stock.enun.TicketPriority;
import com.ibuildsoftware.stock.enun.TicketStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "ticket")
@SequenceGenerator(name = "seq_ticket", sequenceName = "seq_ticket", allocationSize = 1, initialValue = 1)
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_ticket")
    private Long id;

    @Column(nullable = false)
    @NotNull(message = "Ticket title must be provided")
    private String title;

    @Column(nullable = false)
    @NotNull(message = "Ticket description must be provided")
    private String description;

    @ToString.Include
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Ticket type must be provided")
    private TicketType ticketType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Ticket priority must be provided")
    private TicketPriority ticketPriority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Ticket status must be provided")
    private TicketStatus ticketStatus;

    @Column(nullable = false)
    @ToString.Include
    private LocalDate openingDate;

    @ToString.Include
    private LocalDate closingDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "opened_by_user_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "opened_by_user_fk"))
    private Users openedByUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "closed_by_user_id", nullable = true,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "closed_by_user_fk"))
    private Users closedByUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to_user_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "assigned_to_user_fk"))
    private Users assignedToUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "customer_fk"))
    private Users customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "company_fk"))
    private Company company;
}
