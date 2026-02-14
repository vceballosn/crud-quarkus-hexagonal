package application.service;

import application.port.input.CreateClienteUseCase;
import application.port.input.DeleteClienteUseCase;
import application.port.input.GetClienteUseCase;

import domain.repository.ClienteRepositoryPort;
import infrastructure.entity.ClienteEntity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.util.List;

@ApplicationScoped
public class ClienteService implements CreateClienteUseCase, GetClienteUseCase, DeleteClienteUseCase {

    @Inject
    ClienteRepositoryPort repository;

    @Override
    @Transactional
    public ClienteEntity crear(ClienteEntity cliente) {
        return repository.save(cliente);
    }

    @Override
    public List<ClienteEntity> buscarTodos() {
        return repository.findAll();
    }

    @Override
    public ClienteEntity buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new WebApplicationException(
                        Response.status(400).entity("Cliente " + id + " no encontrado").build()
                ));
    }

    @Override
    @Transactional
    public boolean eliminar(Long id) {
        return repository.deleteById(id);
    }
}
