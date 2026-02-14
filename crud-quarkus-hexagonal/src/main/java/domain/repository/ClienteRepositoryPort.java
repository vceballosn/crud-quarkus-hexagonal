package domain.repository;


import infrastructure.entity.ClienteEntity;

import java.util.List;
import java.util.Optional;

public interface ClienteRepositoryPort {
   public ClienteEntity save(ClienteEntity cliente);

   public List<ClienteEntity> findAll();

   public Optional<ClienteEntity> findById(Long id);

  public   boolean deleteById(Long id);
}
