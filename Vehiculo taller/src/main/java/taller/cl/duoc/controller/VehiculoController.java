package taller.cl.duoc.controller;

import taller.cl.duoc.model.Vehiculo;
import taller.cl.duoc.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    @Autowired
    private VehiculoService service;

    // IE 2.2.1: Implementa operaciones CRUD (Crear)
    @PostMapping
    public ResponseEntity<Vehiculo> crear(@Valid @RequestBody Vehiculo vehiculo) {
        Vehiculo nuevoVehiculo = service.registrar(vehiculo);
        return new ResponseEntity<>(nuevoVehiculo, HttpStatus.CREATED);
    }

    // IE 2.2.1: Implementa operaciones CRUD (Leer todos)
    @GetMapping
    public ResponseEntity<List<Vehiculo>> listarTodos() {
        List<Vehiculo> lista = service.listar();
        return ResponseEntity.ok(lista);
    }

    // IE 2.2.1: Leer por ID (Muy útil para la defensa técnica)
    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // IE 2.2.3: Ejemplo de actualización que podría pedir el profe
    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizar(@PathVariable Long id, @Valid @RequestBody Vehiculo detalles) {
        try {
            Vehiculo actualizado = service.actualizar(id, detalles);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}