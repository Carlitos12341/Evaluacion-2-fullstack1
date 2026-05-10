package taller.cl.duoc.controller;

import taller.cl.duoc.model.Cita;
import taller.cl.duoc.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaController {
    @Autowired private CitaService service;

    @PostMapping
    public ResponseEntity<Cita> agendar(@Valid @RequestBody Cita c) {
        return ResponseEntity.status(201).body(service.agendar(c));
    }

    @GetMapping
    public ResponseEntity<List<Cita>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}