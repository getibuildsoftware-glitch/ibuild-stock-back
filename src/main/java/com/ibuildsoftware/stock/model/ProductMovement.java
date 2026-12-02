package com.ibuildsoftware.stock.model;

import com.ibuildsoftware.stock.enun.ProductMovementType;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "product_movement")
@SequenceGenerator(name = "seq_product_movement", sequenceName = "seq_product_movement", allocationSize = 1)
public class ProductMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_product_movement")
    private Long id;

    @DecimalMin(value = "0.1", message = "Minimum value of 0.1 must be provided")
    @Column(nullable = false)
    private Double quantity = 1.0;

    @Column(nullable = false)
    private LocalDate movementDate;

    private BigDecimal amount = BigDecimal.ZERO;

    @NotNull(message = "Movement type must be provided")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductMovementType movementType;

    @NotNull(message = "Product must be provided")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "product_fk"))
    private Product product;

    /* Can represent loss, misplacement, disposal, etc., without being associated with an order */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "orders_id",
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "orders_fk"))
    private Orders order;

    /* No @NotNull: company is assigned from the logged-in user (service), never from the request. The column remains NOT NULL. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "company_fk"))
    private Company company;
}
