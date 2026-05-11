package pe.edu.upeu.service;

import pe.edu.upeu.model.Ciudadano;

import java.util.List;
import java.util.Optional;

public interface CiudadanoService {
    Ciudadano save(Ciudadano c);
    Ciudadano update(Ciudadano c);
    void delete (String curp);
    Optional<Ciudadano> findById(String curp);
    List<Ciudadano> findAll();
}
