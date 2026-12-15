package com.serviciotecnicopcs.controlador;

import com.serviciotecnicopcs.dao.ServicioDAOImpl;
import com.serviciotecnicopcs.dao.ServicioRepositoryDao;
import com.serviciotecnicopcs.modelo.Equipo;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

public class ControladorPrincipal {
    @FXML private TextField txtBuscar;
    @FXML private TableView<Equipo> tablaEquipos;
    @FXML private TableColumn<Equipo, Integer> colId;
    @FXML private TableColumn<Equipo, String> colTipo;
    @FXML private TableColumn<Equipo, String> colMarca;
    @FXML private TableColumn<Equipo, Integer> colAlmacenamiento;
    @FXML private TableColumn<Equipo, Integer> colMeses;
    @FXML private TableColumn<Equipo, String> colDetalle;
    @FXML private TableColumn<Equipo, Integer> colCosto;

    private ServicioRepositoryDao repository;
    private FilteredList<Equipo> listaFiltrada;

    @FXML
    public void initialize() {
        repository = new ServicioRepositoryDao(new ServicioDAOImpl());

        configurarColumnas();
        configurarFiltroDinamico();
        cargarDatosDesdeBD();
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipoEquipo"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colAlmacenamiento.setCellValueFactory(new PropertyValueFactory<>("almacenamientoGb"));
        colMeses.setCellValueFactory(new PropertyValueFactory<>("mesesUso"));
        colDetalle.setCellValueFactory(new PropertyValueFactory<>("detalleEspecifico"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costoServicio"));
    }

    private void configurarFiltroDinamico() {
        listaFiltrada = new FilteredList<>(repository.getEquiposObservable(), p -> true);
        tablaEquipos.setItems(listaFiltrada);

        txtBuscar.textProperty().addListener((obs, valorAnterior, nuevoValor) -> {
            listaFiltrada.setPredicate(equipo -> {
                if (nuevoValor == null || nuevoValor.trim().isEmpty()) return true;
                String filtro = nuevoValor.toLowerCase();
                return equipo.getMarca().toLowerCase().contains(filtro)
                        || equipo.getTipoEquipo().toLowerCase().contains(filtro)
                        || equipo.getDetalleEspecifico().toLowerCase().contains(filtro);
            });
        });
    }

    private void cargarDatosDesdeBD() {
        try {
            repository.cargarDatos();
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", "No se pudieron cargar los servicios: " + e.getMessage());
        }
    }

    @FXML
    private void onNuevoClick() {
        abrirFormulario(null);
    }

    @FXML
    private void onEditarClick() {
        Equipo seleccionado = tablaEquipos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un servicio de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    @FXML
    private void onEliminarClick() {
        Equipo seleccionado = tablaEquipos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un servicio de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION, "¿Eliminar el servicio #" + seleccionado.getId() + " (" + seleccionado.getMarca() + ")?");
        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                repository.eliminar(seleccionado.getId());
            } catch (SQLException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
            }
        }
    }

    private void abrirFormulario(Equipo equipoAEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/serviciotecnicopcs/vista/FormularioServicio.fxml"));
            Parent root = loader.load();

            ControladorFormulario controller = loader.getController();
            controller.inicializarDatos(repository, equipoAEditar);

            Stage stage = new Stage();
            stage.setTitle(equipoAEditar == null ? "Nuevo Servicio" : "Editar Servicio");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Vista", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}