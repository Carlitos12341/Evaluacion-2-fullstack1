package taller.cl.duoc.service;

import taller.cl.duoc.model.Producto;
import taller.cl.duoc.repository.ProductoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {
    private static final Logger logger = LoggerFactory.getLogger(ProductoService.class);
    @Autowired private ProductoRepository repository;

    public Producto guardar(Producto p) {
        logger.info("Actualizando inventario: {} unidades de {}", p.getStock(), p.getNombre());
        return repository.save(p);
    }
    public List<Producto> listar() { return repository.findAll(); }
}