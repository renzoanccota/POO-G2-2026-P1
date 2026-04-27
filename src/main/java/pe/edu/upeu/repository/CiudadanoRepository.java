package pe.edu.upeu.repository;

import pe.edu.upeu.model.Ciudadano;

import java.util.ArrayList;
import java.util.List;

public class CiudadanoRepository {

    public static CiudadanoRepository instace = new CiudadanoRepository();

    public static CiudadanoRepository getInstace() {
        if (instace == null) {
            instace = new CiudadanoRepository();
        }
        return instace;
    }


    List<Ciudadano> ciudadanos = new ArrayList<>();


    public void save(Ciudadano ciudadano) {
        ciudadanos.add(ciudadano);
    }


    public List<Ciudadano> finAll() {
        return ciudadanos;
    }


    public void update(Ciudadano c, int index) {
        ciudadanos.set(index, c);
    }


    public void delete(int index) {
        ciudadanos.remove(index);
    }


    public void cargarDatos() {
        ciudadanos.add(new Ciudadano("Juan Perez", "PE12345678", "12/05/1990", "Av. Peru 123", "Soltero"));
        ciudadanos.add(new Ciudadano("Maria Lopez", "MA87654321", "25/11/1995", "Jr. Junin 456", "Casado"));
    }
}