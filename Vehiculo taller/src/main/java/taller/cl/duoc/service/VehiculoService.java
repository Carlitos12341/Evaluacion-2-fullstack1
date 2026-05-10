package taller.cl.duoc.service;

import taller.cl.duoc.model.Vehiculo;
import taller.cl.duoc.repository.VehiculoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class VehiculoService {
    private static final Logger logger = LoggerFactory.getLogger(VehiculoService.class);
    @Autowired
    private VehiculoRepository repository;

    public Optional<Vehiculo> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Vehiculo> listar() {
        return repository.findAll();
    }

    public Vehiculo registrar(Vehiculo vehiculo) {
        return repository.save(vehiculo);
    }

    public Vehiculo actualizar(Long id, Vehiculo nuevosDatos) {
        return repository.findById(id).map(v -> {
            v.setPatente(nuevosDatos.getPatente());
            v.setMarca(nuevosDatos.getMarca());
            v.setClienteId(nuevosDatos.getClienteId());
            return repository.save(v);
        }).orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
    }
}