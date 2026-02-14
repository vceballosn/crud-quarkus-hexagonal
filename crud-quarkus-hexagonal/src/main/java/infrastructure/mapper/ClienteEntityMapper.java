package infrastructure.mapper;


import infrastructure.entity.ClienteEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "jakarta")
public interface ClienteEntityMapper {
    // Convierte lo que viene de la DB a objeto de negocio puro
    ClienteEntity toDomain(ClienteEntity entity);

    // Convierte el objeto de negocio a entidad para persistir
    ClienteEntity toEntity(ClienteEntity domain);
}
