package pe.edu.upeu.repository;

import pe.edu.upeu.model.Ciudadano;

import java.util.ArrayList;
import java.util.List;

public class CiudadanoRepository {
    // Mantengo tu forma de escribir instace (Singleton)
    public static CiudadanoRepository instace = new CiudadanoRepository();

    public static CiudadanoRepository getInstace() {
        if (instace == null) {
            instace = new CiudadanoRepository();
        }
        return instace;
    }

    // Tu lista en memoria (ArrayList)
    List<Ciudadano> ciudadanos = new ArrayList<>();

    // Create - Guardar en el ArrayList
    public void save(Ciudadano ciudadano) {
        ciudadanos.add(ciudadano);
    }

    // Report - Tu método finAll (con una sola 'n')
    public List<Ciudadano> finAll() {
        return ciudadanos;
    }

    // Update - Reemplazar en el ArrayList
    public void update(Ciudadano c, int index) {
        ciudadanos.set(index, c);
    }

    // Delete - Eliminar del ArrayList
    public void delete(int index) {
        ciudadanos.remove(index);
    }

    // Adaptado con datos de ciudadanos para que la tabla no inicie vacía
    public void cargarDatos() {
        ciudadanos.add(new Ciudadano("Juan Perez", "PE12345678", "12/05/1990", "Av. Peru 123", "Soltero"));
        ciudadanos.add(new Ciudadano("Maria Lopez", "MA87654321", "25/11/1995", "Jr. Junin 456", "Casado"));
    }
}