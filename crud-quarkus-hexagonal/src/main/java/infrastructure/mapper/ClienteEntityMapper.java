package infrastructure.mapper;

import domain.Cliente;
import infrastructure.entity.ClienteEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "jakarta")
public interface ClienteEntityMapper {
    // Convierte lo que viene de la DB a objeto de negocio puro
    Cliente toDomain(ClienteEntity entity);

    // Convierte el objeto de negocio a entidad para persistir
    ClienteEntity toEntity(Cliente domain);
}
