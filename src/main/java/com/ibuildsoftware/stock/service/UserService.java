package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.model.Users;
import com.ibuildsoftware.stock.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<Users> findAll(Long companyId) {
        return userRepository.findAll(companyId);
    }

    public Optional<Users> findById(Long id, Long companyId) {
        return userRepository.findById(id, companyId);
    }

    public Optional<Users> findByLogin(String login) {
        return userRepository.findByLogin(login);
    }

    public Optional<Users> findByLoginAndCompanyId(String login, Long companyId) {
        return userRepository.findByLoginAndCompanyId(login, companyId);
    }

    public Optional<Users> findByCustomerEmployeeId(Long customerEmployeeId, Long companyId) {
        return userRepository.findByCustomerEmployeeId(customerEmployeeId, companyId);
    }

    public Optional<Users> findByPersonId(Long personId, Long companyId) {
        return userRepository.findByPersonId(personId, companyId);
    }

    public List<Users> findAllByLocked(Boolean locked, Long companyId) {
        return userRepository.findAllByLocked(locked, companyId);
    }

    public boolean existsByLogin(String login) {
        return userRepository.existsByLogin(login);
    }

    public boolean existsByLoginAndIdNot(String login, Long id) {
        return userRepository.existsByLoginAndIdNot(login, id);
    }

    public boolean existsByCustomerEmployeeId(Long customerEmployeeId, Long companyId) {
        return userRepository.existsByCustomerEmployeeId(customerEmployeeId, companyId);
    }

    public void deleteById(Long id, Long companyId) {
        userRepository.deleteById(id, companyId);
    }
}
