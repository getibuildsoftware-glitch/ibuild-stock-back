package com.ibuildsoftware.stock.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "message")
@SequenceGenerator(name = "seq_message", sequenceName = "seq_message", allocationSize = 1, initialValue = 1)
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_message")
    private Long id;

    @Column(nullable = false)
    private LocalDate sentDate;

    private Boolean read = false;

    @NotNull(message = "Message content must be provided")
    @Column(nullable = false, columnDefinition = "text")
    private String content;

    @NotBlank(message = "Message attachment must be provided")
    @Column(nullable = false, columnDefinition = "text")
    private String attachment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "ticket_fk")
    )
    private Ticket ticket;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to_user_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "assigned_to_user_fk")
    )
    private Users assignedToUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "customer_fk")
    )
    private Users customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "company_fk")
    )
    private Company company;
}
