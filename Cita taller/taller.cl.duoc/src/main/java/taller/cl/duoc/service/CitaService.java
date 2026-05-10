package taller.cl.duoc.service;

import taller.cl.duoc.model.Cita;
import taller.cl.duoc.repository.CitaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CitaService {
    private static final Logger logger = LoggerFactory.getLogger(CitaService.class);
    @Autowired private CitaRepository repository;

    public Cita agendar(Cita c) {
        logger.info("Agendando nueva cita para vehículo ID: {}", c.getVehiculoId());
        return repository.save(c);
    }
    public List<Cita> listar() { return repository.findAll(); }
}