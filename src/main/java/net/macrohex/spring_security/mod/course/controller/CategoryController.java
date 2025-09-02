package net.macrohex.spring_security.mod.course.controller;

import jakarta.validation.Valid;
import net.macrohex.spring_security.mod.course.dto.SaveCategory;
import net.macrohex.spring_security.mod.course.persistence.entity.Category;
import net.macrohex.spring_security.mod.course.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * @author Martín Medina
 */
@RestController
@RequestMapping("categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<Page<Category>> findAll(Pageable pageable) {

        Page<Category> categoriesPage = categoryService.findAll(pageable);

        if (categoriesPage.hasContent()) {
            return ResponseEntity.ok(categoriesPage);
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("{categoryId}")
    public ResponseEntity<Category> findById(@PathVariable Long categoryId) {

        Optional<Category> category = categoryService.findById(categoryId);

        return category.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());

    }

    @PostMapping
    public ResponseEntity<Category> create(@RequestBody @Valid SaveCategory saveCategory) {

        Category category = categoryService.create(saveCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(category);
    }

    @PostMapping("{categoryId}")
    public ResponseEntity<Category> updateById(@PathVariable Long categoryId, @RequestBody @Valid SaveCategory saveCategory) {

        Category category = categoryService.updateById(categoryId, saveCategory);
        return ResponseEntity.ok(category);
    }

    @PutMapping("{categoryId}/disabled")
    public ResponseEntity<Category> disable(@PathVariable Long categoryId) {

        Category category = categoryService.disableById(categoryId);
        return ResponseEntity.ok(category);
    }
}
