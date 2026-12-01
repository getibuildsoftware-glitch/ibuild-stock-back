package com.ibuildsoftware.stock.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Data
@Entity
@Table(name = "users", uniqueConstraints = {
    @UniqueConstraint(name="unique_customer_employee", columnNames = {"customer_employee_id"}),
    @UniqueConstraint(name="unique_login", columnNames = {"login"}),
    @UniqueConstraint(name="unique_password", columnNames = {"password"})
})
@SequenceGenerator(name = "seq_users", sequenceName = "seq_users", allocationSize = 1, initialValue = 1)
public class Users implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_users")
    private Long id;

    @JsonIgnore
    @NotBlank(message = "Login must be informed")
    @Column(nullable = false, unique = true)
    private String login;

    @JsonIgnore
    @NotBlank(message = "Password must be informed")
    @Column(nullable = false, unique = true)
    private String password;

    private Boolean locked = false;

    private String sessionToken;

    private String sessionRefresh;

    @NotNull(message = "The client or employee must be informed to register their system access user account")
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_employee_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT,
        name = "customer_employee_fk"))
    private CustomerEmployee  customerEmployee;


    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "role_user",
        uniqueConstraints = @UniqueConstraint(name = "unique_role_user",
        columnNames = {"access_id", "user_id"}), //~> Constraint of unit between users and access

        joinColumns = @JoinColumn(name = "user_id", //~> Represents the user table
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "user_fk")),

        inverseJoinColumns = @JoinColumn(name = "access_id", //~> Represents the role table
        foreignKey = @ForeignKey(name = "access_fk"))
    )
    private List<Role> access = new ArrayList<Role>();

    @NotNull(message = "The company should be informed")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "company_id", nullable = false,
        foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "company_fk"))
    private Company company;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return access;
    }

    @Override
    public String getUsername() {
        return this.login;
    }

    @JsonIgnore
    @Override
    public @Nullable String getPassword() {
        return this.password;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @JsonIgnore
    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
