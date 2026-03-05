package infrastructure.rest;

import application.port.input.CreateClienteUseCase;
import application.port.input.DeleteClienteUseCase;
import application.port.input.GetClienteUseCase;
import infrastructure.rest.dto.ErrorResponseDTO;
import infrastructure.mapper.ClienteDTOMapper;
import infrastructure.rest.dto.ClienteDTO;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.jboss.logging.MDC;

import java.util.List;
import org.jboss.logging.Logger;




@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteResource {

    @Inject
    CreateClienteUseCase createUseCase;

    @Inject
    GetClienteUseCase getUseCase;

    @Inject
    DeleteClienteUseCase deleteUseCase;

    @Inject
    ClienteDTOMapper dtoMapper;
    private static final Logger LOG = Logger.getLogger(ClienteResource.class);

    @POST
    @Transactional
    @Operation(summary = "Crear un nuevo cliente", description = "Guarda un objeto Cliente en la base de datos")
    @APIResponses(value = {
            @APIResponse(
                    responseCode = "201",
                    description = "Usuario creado con éxito"
            ),
            @APIResponse(
                    responseCode = "400",
                    description = "Error de validación",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponseDTO.class)
                    )
            )
    })
    public Response crearCliente(@Valid ClienteDTO dto) {

        var cliente = createUseCase.crear(dtoMapper.toDomain(dto));
        return Response.status(Response.Status.CREATED)
                .entity(dtoMapper.toDTO(cliente))
                .build();
    }

    @GET
    @Operation(summary = "Listar clientes por Id", description = "Retorna cliente registrado")
    @APIResponse(responseCode = "200", description = "Consulta de Clientes Satisfactoria")
    @APIResponse(responseCode = "400", description = "Cliente no Encontrado")
    @Path("/{id}")
    public ClienteDTO obtenerPorId(@PathParam("id") Long id) {
        var cliente = getUseCase.buscarPorId(id);
        return dtoMapper.toDTO(cliente);
    }

    @GET
    @Operation(summary = "Listar clientes", description = "Retorna una lista de todos los clientes registrados")
    @APIResponse(responseCode = "200", description = "Consulta de Clientes Satisfactoria")
    @APIResponse(responseCode = "404", description = "Datos no encontrados")
    public List<ClienteDTO> obtenerTodos() {
        //System.out.println("MDC "+MDC.get("traceId"));
        LOG.info("Verificando log con MDC "+MDC.get("traceId") );
        return getUseCase.buscarTodos().stream()

                .map(dtoMapper::toDTO)
                .toList();
    }

    // --- D: DELETE (Eliminar un cliente) ---
    @DELETE
    @Path("/{id}")
    @Transactional
    @Valid
    @Operation(summary = "Eliminar cliente por Id", description = "Elimina Cliente por ID ")
    @APIResponse(responseCode = "204", description = "Eliminacion Satisfactoria")
    @APIResponse(responseCode = "404", description = "{\n" + "    \"error\": \"No se pudo eliminar: El registro no existe\"\n" + "}")
    public Response eliminarCliente(@PathParam("id") Long id) {
        boolean eliminado = deleteUseCase.eliminar(id); 
        if (eliminado) {
            return Response.status(Response.Status.OK)
                    .entity("{\"mensaje\": \"Registro eliminado correctamente\"}")
                    .build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"No se pudo eliminar: El registro no existe\"}")
                    .build();
        }
    }
}
