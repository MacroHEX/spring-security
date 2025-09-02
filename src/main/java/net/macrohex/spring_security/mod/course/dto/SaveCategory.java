package net.macrohex.spring_security.mod.course.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author Martín Medina
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaveCategory implements Serializable {
    @NotBlank
    private String name;
}
