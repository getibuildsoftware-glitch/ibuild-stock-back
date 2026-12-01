package com.ibuildsoftware.stock.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "role_user", uniqueConstraints = {
        @UniqueConstraint(name = "unique_role_user", columnNames = { "access_id", "user_id" })
})
@SequenceGenerator(name = "seq_role_user", sequenceName = "seq_role_user", allocationSize = 1, initialValue = 1)
public class RoleUser {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_role_user")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "access_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "access_fk"))
    private Role access;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "user_fk"))
    private Users user;
}
