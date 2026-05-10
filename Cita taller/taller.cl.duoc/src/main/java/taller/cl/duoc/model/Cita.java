package taller.cl.duoc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Cita {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Future(message = "La fecha de la cita debe ser posterior a la actual")
    private LocalDateTime fechaHora;

    @NotNull(message = "Debe asociar un vehículo")
    private Long vehiculoId;

    @NotBlank(message = "Indique el motivo de la cita")
    private String descripcion;
}