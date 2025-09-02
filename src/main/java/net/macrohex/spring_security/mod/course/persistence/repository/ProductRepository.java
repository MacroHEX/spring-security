package net.macrohex.spring_security.mod.course.persistence.repository;

import net.macrohex.spring_security.mod.course.persistence.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Martín Medina
 */
public interface ProductRepository extends JpaRepository<Product, Long> {
}
