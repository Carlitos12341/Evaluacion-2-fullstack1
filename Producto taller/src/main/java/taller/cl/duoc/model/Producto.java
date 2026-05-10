package taller.cl.duoc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Producto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nombre del repuesto obligatorio")
    private String nombre;

    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    @Positive(message = "El precio debe ser mayor a 0")
    private Double precioUnitario;
}