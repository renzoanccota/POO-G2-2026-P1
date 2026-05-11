package pe.edu.upeu.service;

import pe.edu.upeu.model.Ciudadano;
import pe.edu.upeu.repository.CiudadanoRepository;
import java.util.List;

public class CiudadanoServiceImp implements CiudadanoService {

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
        return cr.finAll();
    }

    @Override
    public void update(Ciudadano c, String curp) {
        cr.update(c, curp);
    }

    @Override
    public void delete(String curp) {
        cr.delete(curp);
    }
}