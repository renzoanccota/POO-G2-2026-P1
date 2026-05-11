package pe.edu.upeu.repository;

import pe.edu.upeu.config.ConexionSQLite;
import pe.edu.upeu.model.Ciudadano;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CiudadanoRepository {

    public static CiudadanoRepository instace = new CiudadanoRepository();

    public Connection con = new ConexionSQLite().conectar();
    PreparedStatement ps;
    ResultSet rs;

    public static CiudadanoRepository getInstace() {
        if (instace == null) {
            instace = new CiudadanoRepository();
        }
        return instace;
    }

    List<Ciudadano> ciudadanos;

    public void save(Ciudadano ciudadano) {
        String sql = "INSERT INTO ciudadano (nombreCompleto, curp, fechaNacimiento, domicilio, estadoCivil) VALUES(?, ?, ?, ?, ?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, ciudadano.getNombreCompleto());
            ps.setString(2, ciudadano.getCurp());
            ps.setString(3, ciudadano.getFechaNacimiento());
            ps.setString(4, ciudadano.getDomicilio());
            ps.setString(5, ciudadano.getEstadoCivil());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Ciudadano> finAll() {
        ciudadanos = new ArrayList<>();
        try {
            ps = con.prepareStatement("select * from ciudadano");
            rs = ps.executeQuery();
            while (rs.next()) {
                Ciudadano c = new Ciudadano();
                c.setCurp(rs.getString("curp"));
                c.setNombreCompleto(rs.getString("nombreCompleto"));
                c.setFechaNacimiento(rs.getString("fechaNacimiento"));
                c.setDomicilio(rs.getString("domicilio"));
                c.setEstadoCivil(rs.getString("estadoCivil"));
                ciudadanos.add(c);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ciudadanos;
    }

    public void update(Ciudadano ciudadano, String curp) {
        String sql = "UPDATE ciudadano SET nombreCompleto=?, fechaNacimiento=?, domicilio=?, estadoCivil=? WHERE curp=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, ciudadano.getNombreCompleto());
            ps.setString(2, ciudadano.getFechaNacimiento());
            ps.setString(3, ciudadano.getDomicilio());
            ps.setString(4, ciudadano.getEstadoCivil());
            ps.setString(5, curp);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(String curp) {
        String sql = "DELETE FROM ciudadano WHERE curp=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, curp);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void cargarDatos() {
        ciudadanos = new ArrayList<>();
        ciudadanos.add(new Ciudadano("Juan Perez", "PE12345678", "12/05/1990", "Av. Peru 123", "Soltero"));
        ciudadanos.add(new Ciudadano("Maria Lopez", "MA87654321", "25/11/1995", "Jr. Junin 456", "Casado"));
    }
}