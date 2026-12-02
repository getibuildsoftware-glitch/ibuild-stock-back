package com.ibuildsoftware.stock.model;

import com.ibuildsoftware.stock.enun.OrderStatus;
import com.ibuildsoftware.stock.enun.OrderType;
import com.ibuildsoftware.stock.enun.PaymentMethod;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "orders")
@SequenceGenerator(name = "seq_orders", sequenceName = "seq_orders", allocationSize = 1)
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_orders")
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Order number must be informed")
    private String orderNumber;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Order status must be informed")
    private OrderStatus orderStatus;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Payment method must be informed")
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Order type must be informed")
    private OrderType orderType;

    @Column(nullable = false)
    @NotNull(message = "Order date must be informed")
    private LocalDate orderDate;

    private LocalDate paymentDate;

    private LocalDate cancellationDate;

    private BigDecimal subtotal = BigDecimal.ZERO;

    private BigDecimal discount = BigDecimal.ZERO;

    private BigDecimal shippingCost = BigDecimal.ZERO;

    private BigDecimal fees = BigDecimal.ZERO;

    private BigDecimal total = BigDecimal.ZERO;

    @Column(name = "stock_deducted", nullable = false)
    private Boolean stockDeducted = false;

    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "seller_fk"))
    private Users seller;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "customer_fk"))
    private Users customer;

    /* Without @NotNull: the company is derived from the logged-in user (service), never from the request. The column remains NOT NULL. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "company_fk"))
    private Company company;

}
