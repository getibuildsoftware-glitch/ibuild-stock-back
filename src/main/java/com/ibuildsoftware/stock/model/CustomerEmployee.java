package com.ibuildsoftware.stock.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "customer_employee")
public class CustomerEmployee {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_customer_employee")
    private Long id;
}
