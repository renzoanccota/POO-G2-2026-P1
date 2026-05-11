package pe.edu.upeu.service;

import pe.edu.upeu.model.Ciudadano;
import java.util.List;

public interface CiudadanoService {
    void save(Ciudadano c);
    List<Ciudadano> finAll();
    void update(Ciudadano c, String curp);
    void delete(String curp);
}
