package net.macrohex.spring_security.mod.course.service;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import net.macrohex.spring_security.mod.course.dto.SaveProduct;
import net.macrohex.spring_security.mod.course.exception.ObjectNotFoundException;
import net.macrohex.spring_security.mod.course.persistence.entity.Category;
import net.macrohex.spring_security.mod.course.persistence.entity.Product;
import net.macrohex.spring_security.mod.course.persistence.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * @author Martín Medina
 */
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Page<Product> findAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public Optional<Product> findById(Long productId) {
        return productRepository.findById(productId);
    }

    @Transactional
    public Product create(@Valid SaveProduct saveProduct) {
        Product product = new Product();

        return getProduct(saveProduct, product);
    }

    @Transactional
    public Product updateById(Long productId, @Valid SaveProduct saveProduct) {

        Product product = productRepository.findById(productId).orElseThrow(() -> new ObjectNotFoundException("Product not found with id " + productId));

        return getProduct(saveProduct, product);
    }

    @Transactional
    public Product disableById(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new ObjectNotFoundException("Product not found with id " + productId));

        product.setStatus(Product.ProductStatus.DISABLED);
        return productRepository.save(product);
    }

    // ::: internal
    //
    private Product getProduct(@Valid SaveProduct saveProduct, Product product) {
        product.setName(saveProduct.getName());
        product.setPrice(saveProduct.getPrice());
        product.setStatus(Product.ProductStatus.ENABLED);

        Category category = new Category();
        category.setId(saveProduct.getCategoryId());
        product.setCategory(category);

        return productRepository.save(product);
    }
}
