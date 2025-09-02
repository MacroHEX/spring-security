package net.macrohex.spring_security.mod.course.service;

import jakarta.validation.Valid;
import net.macrohex.spring_security.mod.course.dto.SaveCategory;
import net.macrohex.spring_security.mod.course.exception.ObjectNotFoundException;
import net.macrohex.spring_security.mod.course.persistence.entity.Category;
import net.macrohex.spring_security.mod.course.persistence.repository.CategoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * @author Martín Medina
 */
@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Page<Category> findAll(Pageable pageable) {
        return categoryRepository.findAll(pageable);
    }

    public Optional<Category> findById(Long categoryId) {
        return categoryRepository.findById(categoryId);
    }

    public Category create(@Valid SaveCategory saveCategory) {
        Category category = new Category();

        category.setName(saveCategory.getName());
        return categoryRepository.save(category);
    }

    public Category updateById(Long categoryId, @Valid SaveCategory saveCategory) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ObjectNotFoundException("Category not found with id " + categoryId));

        category.setName(saveCategory.getName());

        return categoryRepository.save(category);
    }

    public Category disableById(Long categoryId) {

        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ObjectNotFoundException("Category not found with id " + categoryId));

        category.setStatus(Category.CategoryStatus.DISABLED);
        return categoryRepository.save(category);
    }
}
