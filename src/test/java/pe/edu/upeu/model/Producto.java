package pe.edu.upeu.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {
    private String idProducto;
    private String nombre;
    private Double preUnitario;
    private Double porceUtil;
    private String talla;
    private String color;
    private Integer stock;
    private Categoria idCateg;
}
