package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.model.Company;
import com.ibuildsoftware.stock.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public Optional<Company> findById(Long id) {
        return companyRepository.findById(id);
    }

    public Optional<Company> findByPersonId(Long personId) {
        return companyRepository.findByPersonId(personId);
    }

    public List<Company> findAllByPlanId(Long planId) {
        return companyRepository.findAllByPlanId(planId);
    }

    public List<Company> findAllByAtivePlan(Boolean ativePlan) {
        return companyRepository.findAllByAtivePlan(ativePlan);
    }

    public List<Company> findAllByBlockage(Boolean blockage) {
        return companyRepository.findAllByBlockage(blockage);
    }

    public boolean existsByPersonId(Long personId) {
        return companyRepository.existsByPersonId(personId);
    }
}
