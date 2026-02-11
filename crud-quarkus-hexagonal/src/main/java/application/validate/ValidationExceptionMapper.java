package application.validate;// Archivo: test.validate.test.validate.ValidationExceptionMapper.ValidationExceptionMapper.java

import application.response.ErrorResponseDTO;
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

    // 1. INYECTAR EL VALOR REAL DEL MENSAJE DESDE EL YML
    // Esto es CRUCIAL para que el mensaje aparezca.
    @Inject
    @ConfigProperty(name = "app.validacion.telefono-mensaje")
    String mensajeTelefonoInvalido;

    @Override
    public Response toResponse(ConstraintViolationException exception) {

        int statusCode = Response.Status.BAD_REQUEST.getStatusCode();
        String descripcionGenerica = "Datos de entrada inválidos";

        // Iterar sobre las violaciones para verificar si alguna es el error de teléfono
        boolean isTelefonoError = exception.getConstraintViolations().stream()
                // Buscamos si el template (la clave) coincide con la que definimos en @test.validate.TelefonoValido
                .anyMatch(cv -> cv.getMessageTemplate().equals("{app.validacion.telefono-mensaje}"));

        // 2. CONSTRUIR EL DTO DE ERROR USANDO LA VARIABLE INYECTADA
        String mensajeDetalles;
        if (isTelefonoError) {
            // Si el error es específicamente el de teléfono, usamos el valor inyectado del YML
            mensajeDetalles = mensajeTelefonoInvalido;
        } else {
            // Si es otro error de validación (@NotBlank, @Size), recolectamos todos los mensajes
            mensajeDetalles = exception.getConstraintViolations().stream()
                    // Usar getMessage() aquí funciona si el framework resolvió otros mensajes estándar
                    .map(cv -> cv.getMessage())
                    .collect(Collectors.joining("; "));
        }

        // Asumiendo que test.model.ErrorResponseDTO tiene un constructor (String estado, int codigoHttp, String descripcion, String detalles)
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                "ERROR",
                statusCode,
                descripcionGenerica,
                mensajeDetalles // Aquí va el valor real del YML (si isTelefonoError es true)
        );

        // 3. Devolver la respuesta HTTP 400
        return Response.status(statusCode)
                .entity(errorResponse)
                .type(MediaType.APPLICATION_JSON) // Aseguramos que la respuesta sea JSON
                .build();
    }

    @Provider // Indica a JAX-RS que es un proveedor (componente que usa el framework)
    public static class ValidationExceptionMapper12 implements ExceptionMapper<ConstraintViolationException> {

        @Override
        public Response toResponse(ConstraintViolationException exception) {

            // 1. Recolectar todos los mensajes de error de las violaciones
            String errores = exception.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.joining(", ")); // Une todos los mensajes con coma y espacio

            // 2. Construir el cuerpo de la respuesta JSON personalizada
            // NOTA: Usamos un String simple para construir el JSON rápidamente aquí,
            // pero en un entorno real podrías usar un objeto Mapa/POJO.
            String jsonError = String.format("{\"estado\": \"ERROR\", \"codigo_http\": 400, \"descripcion\": \"Datos de entrada inválidos\", \"detalles\": \"%s\"}", errores);

            // 3. Devolver la respuesta HTTP 400 (Bad Request)
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(jsonError)
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }
    }
}