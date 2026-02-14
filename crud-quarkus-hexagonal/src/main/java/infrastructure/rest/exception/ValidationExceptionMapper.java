package infrastructure.rest.exception;

import infrastructure.rest.dto.ErrorResponseDTO;
import jakarta.inject.Inject;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.stream.Collectors;

@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Inject
    @ConfigProperty(name = "app.validacion.telefono-mensaje")
    String mensajeTelefonoInvalido;

    @Override
    public Response toResponse(ConstraintViolationException exception) {

        int statusCode = Response.Status.BAD_REQUEST.getStatusCode();
        String descripcionGenerica = "Datos de entrada inválidos";

        boolean isTelefonoError = exception.getConstraintViolations().stream()
                .anyMatch(cv -> cv.getMessageTemplate().equals("{app.validacion.telefono-mensaje}"));

        String mensajeDetalles;
        if (isTelefonoError) {
            mensajeDetalles = mensajeTelefonoInvalido;
        } else {
            mensajeDetalles = exception.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.joining("; "));
        }

        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                "ERROR",
                statusCode,
                descripcionGenerica,
                mensajeDetalles
        );

        return Response.status(statusCode)
                .entity(errorResponse)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }

    // Removed the weird static inner class provider which seemed redundant and potentially conflicting.
}
