package pe.edu.upeu.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {
    private String idUsuario;
    private String usuario;
    private String clave;
    private String perfil;
    private String estado;
}