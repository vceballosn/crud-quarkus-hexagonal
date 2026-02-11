package domain.repository;

import domain.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteRepositoryPort {
   public Cliente save(Cliente cliente);

   public List<Cliente> findAll();

   public Optional<Cliente> findById(Long id);

  public   boolean deleteById(Long id);
}
