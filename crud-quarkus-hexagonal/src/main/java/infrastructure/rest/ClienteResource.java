package infrastructure.rest;

import application.response.ErrorResponseDTO;
import domain.Cliente;
import domain.service.ClienteService;
import infrastructure.mapper.ClienteEntityMapper;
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

import java.util.List;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteResource {

    @Inject
    ClienteService clienteService; // Lógica de aplicación

    @Inject
    ClienteEntityMapper clienteMapper;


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


    public Response crearCliente( Cliente dto) {
        var cliente = clienteService.crear(dto);
        return Response.status(Response.Status.CREATED)
                .entity(clienteMapper.toEntity(cliente))
                .build();
    }

    @GET
    @Operation(summary = "Listar clientes por Id", description = "Retorna  cliente registrado")
    @APIResponse(responseCode = "200", description = "Consulta de Clientes Sactifactoria")
    @APIResponse(responseCode = "400", description = "Cliente no Encontrado")
    @Path("/{id}")
    public Cliente obtenerPorId(@PathParam("id") Long id) {
        var cliente = clienteService.buscarPorId(id);
        return cliente;
    }

    @GET
    @Operation(summary = "Listar clientes", description = "Retorna una lista de todos los clientes registrados")
    @APIResponse(responseCode = "200", description = "Consulta de Clientes Sactifactoria")
    @APIResponse(responseCode = "404", description = "Datos no encontrados")
    public List<Cliente> obtenerTodos() {
        return clienteService.buscarTodos();
    }

    // --- D: DELETE (Eliminar un cliente) ---
    @DELETE
    @Path("/{id}")
    @Transactional
    @Valid
    @Operation(summary = "Eliminar cliente por Id", description = "Elimina Cliente por ID ")
    @APIResponse(responseCode = "204", description = "Eliminacion Sactifactoria")
    @APIResponse(responseCode = "404", description = "{\n" + "    \"error\": \"No se pudo eliminar: El registro no existe\"\n" + "}")
    public Response eliminarCliente(@PathParam("id") Long id) {
        boolean eliminado = clienteService.eliminar(id); // Panache: Eliminar por ID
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
