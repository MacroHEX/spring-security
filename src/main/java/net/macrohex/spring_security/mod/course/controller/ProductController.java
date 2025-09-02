package net.macrohex.spring_security.mod.course.controller;

import jakarta.validation.Valid;
import net.macrohex.spring_security.mod.course.dto.SaveProduct;
import net.macrohex.spring_security.mod.course.persistence.entity.Product;
import net.macrohex.spring_security.mod.course.service.ProductService;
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
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<Page<Product>> findAll(Pageable pageable) {

        Page<Product> productsPage = productService.findAll(pageable);

        if (productsPage.hasContent()) {
            return ResponseEntity.ok(productsPage);
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> findById(@PathVariable Long productId) {

        Optional<Product> product = productService.findById(productId);

        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());

    }

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody @Valid SaveProduct saveProduct) {

        Product product = productService.create(saveProduct);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Product> update(@PathVariable Long productId,
                                          @RequestBody @Valid SaveProduct saveProduct) {

        Product product = productService.updateById(productId, saveProduct);
        return ResponseEntity.ok(product);
    }

    @PutMapping("/{productId}/disabled")
    public ResponseEntity<Product> disable(@PathVariable Long productId) {

        Product product = productService.disableById(productId);
        return ResponseEntity.ok(product);
    }
}
