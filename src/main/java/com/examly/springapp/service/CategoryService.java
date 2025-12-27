package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.Category;

public interface CategoryService {
    Category saveCategory(Category category);
    List<Category> getAllCategories();
    Optional<Category> getCategoryById(Long id);
    void deleteCategory(Long id);
    Page<Category> getCategoriesWithPagination(Pageable pageable);
}