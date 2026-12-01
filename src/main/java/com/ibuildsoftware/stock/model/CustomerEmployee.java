package com.ibuildsoftware.stock.model;

import com.ibuildsoftware.stock.enun.CustomerEmployeeType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "customer_employee", uniqueConstraints = {
    @UniqueConstraint(name = "unique_person_user", columnNames = {"user_id","person_id"}),
    @UniqueConstraint(name = "unique_user", columnNames = {"user_id"}),
    @UniqueConstraint(name = "unique_person", columnNames = {"person_id"})
})
@SequenceGenerator(name = "seq_customer_employee",
    sequenceName = "seq_customer_employee",
    allocationSize = 1, initialValue = 1)
public class CustomerEmployee {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_customer_employee")
    private Long id;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Select the person's relationship type.")
    @Column(nullable = false, name = "customer_employee_type")
    private CustomerEmployeeType customerEmployeeType;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = true,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "user_fk"))
    private Users users;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "person_fk"))
    @NotNull(message = "The person should be informed")
    private Person person;
}
