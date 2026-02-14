package application.port.input;


import infrastructure.entity.ClienteEntity;

public interface CreateClienteUseCase {
    ClienteEntity crear(ClienteEntity cliente);
}
