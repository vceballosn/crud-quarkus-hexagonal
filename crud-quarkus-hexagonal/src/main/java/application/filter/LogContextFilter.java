package application.filter;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;
import org.jboss.logging.MDC;

@Provider
public class LogContextFilter implements ContainerRequestFilter, ContainerResponseFilter {

    @Override
    public void filter(ContainerRequestContext requestContext) {
        // Aquí obtienes el ID, ya sea de un header o generas uno
        String traceId = requestContext.getHeaderString("X-Trace-Id");
        if (traceId == null) traceId = "GEN-" + java.util.UUID.randomUUID().toString().substring(0,8);

        MDC.put("traceId", traceId);
        MDC.put("user", "vceballos"); // O sacarlo del contexto de seguridad
    }

    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) {
        MDC.clear(); // Limpiar al terminar la respuesta para evitar fugas de memoria
    }
}
