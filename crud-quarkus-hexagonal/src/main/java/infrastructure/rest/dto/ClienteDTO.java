package infrastructure.rest.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(name = "ClienteDTO", description = "Objeto de Transferencia de Datos para Cliente")
public class ClienteDTO {

    @Schema(description = "ID único del cliente (solo lectura)", example = "1", readOnly = true)
    public Long id;

    @Schema(description = "Nombre del cliente", example = "Samael", required = true)
    @NotBlank(message = "El nombre es obligatorio.")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres.")
    public String nombre;

    @Schema(description = "Apellido del cliente", example = "Pérez", required = true)
    @NotBlank(message = "El apellido es obligatorio.")
    @Size(min = 2, max = 50, message = "El apellido debe tener entre 2 y 50 caracteres.")
    public String apellido;

    @Schema(description = "Número de teléfono", example = "04121234567")
    @NotBlank(message = "El Telefono es obligatorio.")
    @Pattern(regexp = "^04(26|16|14|24|12|22)\\d{7}$",
            message = "El teléfono no cumple el formato (0412/0422/0414/0424/0426/0416) o la estructura xxxxxxxxxxx.")
    public String telefono;

    @Schema(description = "Tipo de Telefono ", example = "Movil")
    public String tipoTelefono;

    @Schema(description = "Email del cliente", example = "samael.perez@gmail.com")
    @NotBlank(message = "El email es obligatorio.")
    @Email(message = "El email debe ser válido.")
    public String email;
}
