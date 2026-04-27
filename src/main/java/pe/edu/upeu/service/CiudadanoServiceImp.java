package pe.edu.upeu.service;

import pe.edu.upeu.model.Ciudadano;
import pe.edu.upeu.repository.CiudadanoRepository;
import java.util.List;

public class CiudadanoServiceImp implements CiudadanoService {

    // Conectamos con el repositorio de ciudadanos que ya tienes
    CiudadanoRepository cr = CiudadanoRepository.getInstace();

    private static CiudadanoService instance;

    public static CiudadanoService getInstance() {
        if (instance == null) {
            instance = new CiudadanoServiceImp();
        }
        return instance;
    }

    @Override
    public void save(Ciudadano c) {
        cr.save(c);
    }

    @Override
    public List<Ciudadano> finAll() {
        // Si no hay nada, cargamos los datos de prueba que pusiste en el Repositorio
        if (cr.finAll().isEmpty()) {
            cr.cargarDatos();
        }
        return cr.finAll();
    }

    @Override
    public void update(Ciudadano c, int index) {
        cr.update(c, index);
    }

    @Override
    public void delete(int index) {
        cr.delete(index);
    }
}