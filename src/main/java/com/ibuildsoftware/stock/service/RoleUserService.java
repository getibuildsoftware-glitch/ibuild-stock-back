package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.model.RoleUser;
import com.ibuildsoftware.stock.repository.RoleUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleUserService {

    private final RoleUserRepository roleUserRepository;

    public RoleUserService(RoleUserRepository roleUserRepository) {
        this.roleUserRepository = roleUserRepository;
    }

    public List<RoleUser> findAll(Long companyId) {
        return roleUserRepository.findAll(companyId);
    }

    public List<RoleUser> findAllByUserId(Long userId, Long companyId) {
        return roleUserRepository.findAllByUserId(userId, companyId);
    }

    public List<RoleUser> findAllByRoleId(Long roleId, Long companyId) {
        return roleUserRepository.findAllByRoleId(roleId, companyId);
    }

    public boolean existsByUserIdAndRoleId(Long userId, Long roleId, Long companyId) {
        return roleUserRepository.existsByUserIdAndRoleId(userId, roleId, companyId);
    }

    public void deleteByUserIdAndRoleId(Long userId, Long roleId, Long companyId) {
        roleUserRepository.deleteByUserIdAndRoleId(userId, roleId, companyId);
    }
}
