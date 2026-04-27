package pe.edu.upeu.service;

import pe.edu.upeu.model.Ciudadano;
import java.util.List;

public interface CiudadanoService {
    void save(Ciudadano c);
    List<Ciudadano> finAll(); // Mantengo el nombre con una sola 'n' como lo tienes
    void update(Ciudadano c, int index);
    void delete(int index);
}
