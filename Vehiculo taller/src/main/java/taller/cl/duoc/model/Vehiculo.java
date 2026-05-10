package taller.cl.duoc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Vehiculo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Patente es obligatoria")
    @Pattern(regexp = "^[A-Z]{2}[0-9]{4}|[A-Z]{4}[0-9]{2}$", message = "Formato de patente inválido (ej: AA1111 o AAAA11)")
    private String patente;

    @NotBlank(message = "Marca es obligatoria")
    private String marca;

    @NotNull(message = "Debe ingresar el ID del cliente dueño")
    private Long clienteId; // ID del microservicio Clientes
}