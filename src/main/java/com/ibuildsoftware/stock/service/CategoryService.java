package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.model.Category;
import com.ibuildsoftware.stock.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

        public List<Category> findAll(Long companyId) {
            return categoryRepository.findAll(companyId);
        }

        public List<Category> findByName(String name, Long companyId) {
            return categoryRepository.findByName(name, companyId);
        }

        public Boolean existsByName(String name, Long companyId) {
            return categoryRepository.existsByName(name, companyId);
        }

        public Boolean existsByNameAndIdNot(Long id, String name, Long companyId) {
            return categoryRepository.existsByNameAndIdNot(id, name, companyId);
        }

        public void deleteById(Long id, Long companyId){
            categoryRepository.deleteById(id,companyId);
        }



}
