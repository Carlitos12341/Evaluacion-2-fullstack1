package taller.cl.duoc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Reparacion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull private Long citaId;
    @NotBlank private String mecanicoResponsable;
    @NotBlank private String detalle;
    @Positive private Double costoTotal;
}