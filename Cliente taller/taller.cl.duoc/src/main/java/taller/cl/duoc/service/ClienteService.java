package taller.cl.duoc.service;

import taller.cl.duoc.model.Cliente;
import taller.cl.duoc.repository.ClienteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {
    private static final Logger logger = LoggerFactory.getLogger(ClienteService.class);

    @Autowired
    private ClienteRepository repository;

    public Cliente guardar(Cliente c) {
        logger.info("Registrando nuevo cliente: {}", c.getNombre());
        return repository.save(c);
    }

    public List<Cliente> listar() {
        logger.info("Consultando lista de clientes");
        return repository.findAll();
    }
}