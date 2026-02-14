package application.port.input;

import infrastructure.entity.ClienteEntity;

import java.util.List;

public interface GetClienteUseCase {
    ClienteEntity buscarPorId(Long id);
    List<ClienteEntity> buscarTodos();
}
