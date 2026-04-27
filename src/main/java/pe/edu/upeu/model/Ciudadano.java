package pe.edu.upeu.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor  //
public class Ciudadano {
    private String nombreCompleto;
    private String curp;
    private String fechaNacimiento;
    private String domicilio;
    private String estadoCivil;
}