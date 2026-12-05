package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.model.Role;
import com.ibuildsoftware.stock.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Optional<Role> findByAccess(String access) {
        return roleRepository.findByAccess(access);
    }

    public boolean existsByAccess(String access) {
        return roleRepository.existsByAccess(access);
    }

    public boolean existsById(Long id) {
        return roleRepository.existsById(id);
    }
}
