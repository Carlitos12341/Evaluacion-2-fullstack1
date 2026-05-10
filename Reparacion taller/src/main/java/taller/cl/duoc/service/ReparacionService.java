package taller.cl.duoc.service;

import taller.cl.duoc.model.Reparacion;
import taller.cl.duoc.repository.ReparacionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReparacionService {
    private static final Logger logger = LoggerFactory.getLogger(ReparacionService.class);
    @Autowired private ReparacionRepository repository;

    public Reparacion finalizar(Reparacion r) {
        logger.info("Iniciando registro de reparación para Cita ID: {}", r.getCitaId());
        Reparacion guardada = repository.save(r);
        logger.info("Reparación finalizada exitosamente con costo: ${}", r.getCostoTotal());
        return guardada;
    }
}