package infrastructure;


import domain.repository.ClienteRepositoryPort;
import infrastructure.entity.ClienteEntity;
import infrastructure.mapper.ClienteEntityMapper;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped // 1. Indispensable para que CDI funcione
public class PanacheClienteRepository implements ClienteRepositoryPort{

    // Internal Panache helper class to handle ORM operations
    @ApplicationScoped
    public static class PanacheInternalRepository implements PanacheRepository<ClienteEntity> {
        // This inner class handles the Panache specifics
    }

    @Inject
    PanacheInternalRepository internalRepository;

    @Inject
    ClienteEntityMapper mapper;


    @Override
    public ClienteEntity save(ClienteEntity cliente) {
        ClienteEntity entity = mapper.toEntity(cliente);
        internalRepository.persist(entity);
        return mapper.toDomain(entity);
    }

    @Override
    public List<ClienteEntity> findAll() {
        // We call Panache's listAll() which returns a List<Entity>
        // and map it to our Domain Model if necessary
        return internalRepository.listAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ClienteEntity> findById(Long id) {
        // Aquí llamamos al findById de Panache (que devuelve ClienteEntity)
        // y lo transformamos a nuestro modelo de Dominio (Cliente)
        return internalRepository.findByIdOptional(id)
                .map(mapper::toDomain);
    }

    @Override
    public boolean deleteById(Long id) {
        return internalRepository.deleteById(id);
    }
}