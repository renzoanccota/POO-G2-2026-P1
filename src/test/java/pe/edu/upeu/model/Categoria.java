package pe.edu.upeu.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Categoria {
    private String idCateg;
    private String nombre;
}