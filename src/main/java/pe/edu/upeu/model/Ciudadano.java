package pe.edu.upeu.model;

import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.annotation.MappedProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
@MappedEntity (value="ciudadano")
@ToString

@Setter
@Getter

@NoArgsConstructor

@AllArgsConstructor

public class Ciudadano {
    @Id
    @MappedProperty("curp")
    @NotBlank(message="El campo Curp es obligatorio")
    @Size(min= 8, max=20, message= "El campo Curp debe tener entre 8 a 20 caracteres")
    private String curp;
    @MappedProperty("nombreCompleto")

    private String nombreCompleto;
    @MappedProperty("fechaNacimiento")

    private String fechaNacimiento;
    @MappedProperty("domicilio")

    private String domicilio;
    @MappedProperty("estadocivil")
    @NotBlank(message = "El campo Estado Civil es obligatorio")
    @Pattern(regexp = "casado|soltero|divorciado", message = "El estado civil debe ser 'casado', 'soltero' o 'divorciado'")
    private String estadoCivil;
}
