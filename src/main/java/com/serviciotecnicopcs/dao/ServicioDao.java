package com.serviciotecnicopcs.dao;

import com.serviciotecnicopcs.modelo.Equipo;
import java.sql.SQLException;
import java.util.List;

public interface ServicioDao {
    void registrar(Equipo equipo) throws SQLException;
    List<Equipo> listarTodos() throws SQLException;
    void actualizar(Equipo equipo) throws SQLException;
    void eliminar(int id) throws SQLException;
}
