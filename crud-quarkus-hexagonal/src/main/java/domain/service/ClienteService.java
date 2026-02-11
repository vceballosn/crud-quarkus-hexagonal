package domain.service;

import domain.Cliente;
import infrastructure.PanacheClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.util.List;
@ApplicationScoped
public class ClienteService {

    @Inject
    PanacheClienteRepository repository;

    @Transactional
    public Cliente crear(Cliente cliente) {
        return repository.save(cliente);
    }

    public List<Cliente> buscarTodos() {
        return repository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new WebApplicationException(
                        Response.status(400).entity("Cliente " + id + " no encontrado").build()
                ));
    }

    @Transactional
    public boolean eliminar(Long id) {
        boolean opcion = repository.deleteById(id);
     /*   if (!opcion) {
            throw new RuntimeException("No se pudo eliminar");
        }*/
        return opcion;
    }
}
