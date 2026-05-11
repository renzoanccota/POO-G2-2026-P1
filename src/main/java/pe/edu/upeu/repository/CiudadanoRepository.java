package pe.edu.upeu.repository;

import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;
import pe.edu.upeu.model.Ciudadano;

import java.util.List;

@JdbcRepository(dialect = Dialect.H2)

public interface CiudadanoRepository extends CrudRepository<Ciudadano, String> {
    List<Ciudadano> findByCurpContainsIgnoreCase(String curp);
    List<Ciudadano> findByNombreCompletoContains(String nombreCompleto);
}
