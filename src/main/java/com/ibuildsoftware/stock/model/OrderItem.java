package com.ibuildsoftware.stock.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
@Table(name = "order_item")
@SequenceGenerator(name = "seq_order_item", sequenceName = "seq_order_item", allocationSize = 1)
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_order_item")
    private Long id;

    @DecimalMin(value = "0.1", message = "Minimum quantity of 0.1 must be provided")
    @Column(nullable = false)
    private Double quantity = 1.0;

    private BigDecimal subtotal = BigDecimal.ZERO;

    /* Product price frozen at the time of sale (server-defined) */
    @Column(name = "unit_price", nullable = false)
    private BigDecimal unitPrice = BigDecimal.ZERO;

    private BigDecimal discount = BigDecimal.ZERO;

    private BigDecimal total = BigDecimal.ZERO;

    @NotNull(message = "Product must be provided")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "product_fk"))
    private Product product;

    @NotNull(message = "Order must be provided")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "order_fk"))
    private Orders order;

    /* No @NotNull: company is assigned from the logged-in user (service), never from the request. The column remains NOT NULL. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "company_fk"))
    private Company company;

}
