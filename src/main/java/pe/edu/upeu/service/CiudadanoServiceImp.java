package pe.edu.upeu.service;

import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;
import pe.edu.upeu.model.Ciudadano;
import pe.edu.upeu.repository.CiudadanoRepository;

import java.util.List;
import java.util.Optional;

@Transactional
@Singleton
public class CiudadanoServiceImp implements CiudadanoService {
    private final CiudadanoRepository repo;

    public CiudadanoServiceImp(CiudadanoRepository repo) {
        this.repo = repo;
    }

    @Override
    public Ciudadano save(Ciudadano c) {
        return repo.save(c);
    }

    @Override
    public Ciudadano update(Ciudadano c) {
        return repo.update(c);
    }

    @Override
    public void delete(String curp) {
        repo.deleteById(curp);
    }

    @Override
    public Optional<Ciudadano> findById(String curp) {
        return repo.findById(curp);
    }

    @Override
    public List<Ciudadano> findAll() {
        return repo.findAll();
    }
}