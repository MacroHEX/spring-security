package net.macrohex.spring_security.mod.course.persistence.repository;

import net.macrohex.spring_security.mod.course.persistence.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Martín Medina
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
