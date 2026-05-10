package taller.cl.duoc.controller;

import taller.cl.duoc.model.Producto;
import taller.cl.duoc.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    @Autowired private ProductoService service;

    @PostMapping
    public ResponseEntity<Producto> guardar(@Valid @RequestBody Producto p) {
        return ResponseEntity.status(201).body(service.guardar(p));
    }

    @GetMapping
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}