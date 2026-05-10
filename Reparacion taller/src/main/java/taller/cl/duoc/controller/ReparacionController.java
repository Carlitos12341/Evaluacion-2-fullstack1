package taller.cl.duoc.controller;

import taller.cl.duoc.model.Reparacion;
import taller.cl.duoc.service.ReparacionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reparaciones")
public class ReparacionController {
    @Autowired private ReparacionService service;

    @PostMapping
    public ResponseEntity<Reparacion> crear(@Valid @RequestBody Reparacion r) {
        return new ResponseEntity<>(service.finalizar(r), HttpStatus.CREATED);
    }
}