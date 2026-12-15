package com.serviciotecnicopcs.dao;

import com.serviciotecnicopcs.modelo.Equipo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.SQLException;

public class ServicioRepositoryDao {
    private final ServicioDao servicioDAO;
    private final ObservableList<Equipo> listaObservable;

    public ServicioRepositoryDao(ServicioDao servicioDAO) {
        this.servicioDAO = servicioDAO;
        this.listaObservable = FXCollections.observableArrayList();
    }

    public ObservableList<Equipo> getEquiposObservable() {
        return listaObservable;
    }

    public void cargarDatos() throws SQLException {
        listaObservable.setAll(servicioDAO.listarTodos());
    }

    public void guardar(Equipo equipo) throws SQLException {
        if (equipo.getId() == 0) {
            servicioDAO.registrar(equipo);
        } else {
            servicioDAO.actualizar(equipo);
        }
        cargarDatos();
    }

    public void eliminar(int id) throws SQLException {
        servicioDAO.eliminar(id);
        cargarDatos();
    }
}