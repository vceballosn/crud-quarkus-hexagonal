package domain;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(name = "Persona", description = "Representación de los datos de una persona")
public class Cliente {
    @Schema(description = "ID único de la persona", example = "1")
    public Long id;
    @Schema(description = "Nombre de la persona", example = "Samael", required = true)
    public String nombre;
    @Schema(description = "Apellido de la persona", example = "Pérez", required = true)
    public String apellido;
    @Schema(description = "Número de teléfono de contacto", example = "04121234567")
    public String telefono;
    @Schema(description = "Tipo de Telefono ", example = "Movil")
    public  String tipoTelefono;
    @Schema(description = "Dirección de correo electrónico", example = "samael.perez@gmail.com")
    public String email;
}
