package pe.edu.upeu.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {
    private String dni;
    private String nombre;
    private String direccion;
    private String celular;
}
