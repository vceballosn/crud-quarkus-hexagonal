package infrastructure.mapper;


import infrastructure.entity.ClienteEntity;
import infrastructure.rest.dto.ClienteDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "jakarta")
public interface ClienteDTOMapper {
    ClienteDTO toDTO(ClienteEntity domain);
    ClienteEntity toDomain(ClienteDTO dto);
}
