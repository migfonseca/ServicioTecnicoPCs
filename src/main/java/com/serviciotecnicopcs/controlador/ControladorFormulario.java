package com.serviciotecnicopcs.controlador;

import com.serviciotecnicopcs.dao.ServicioRepositoryDao;
import com.serviciotecnicopcs.modelo.Equipo;
import com.serviciotecnicopcs.modelo.Notebook;
import com.serviciotecnicopcs.modelo.Ordenador;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;

public class ControladorFormulario {
    @FXML private Label lblTitulo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtAlmacenamiento;
    @FXML private TextField txtMesesUso;

    @FXML private VBox boxNotebook;
    @FXML private TextField txtModelo;
    @FXML private CheckBox chkGarantia;

    @FXML private VBox boxOrdenador;
    @FXML private CheckBox chkTarjetaGrafica;

    @FXML private Label lblCostoEstimado;

    private ServicioRepositoryDao repository;
    private Equipo equipoEdicion;

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("Notebook", "Ordenador");
        cmbTipo.setValue("Notebook");

        cmbTipo.valueProperty().addListener((obs, oldVal, newVal) -> {
            actualizarPanelesVisibles();
            actualizarPrecioEnVivo();
        });
        chkGarantia.selectedProperty().addListener((obs, o, n) -> actualizarPrecioEnVivo());
        chkTarjetaGrafica.selectedProperty().addListener((obs, o, n) -> actualizarPrecioEnVivo());

        actualizarPanelesVisibles();
        actualizarPrecioEnVivo();
    }

    public void inicializarDatos(ServicioRepositoryDao repository, Equipo equipoAEditar) {
        this.repository = repository;
        this.equipoEdicion = equipoAEditar;

        if (equipoEdicion != null) {
            lblTitulo.setText("Editar Servicio #" + equipoEdicion.getId());
            cmbTipo.setDisable(true);
            txtMarca.setText(equipoEdicion.getMarca());
            txtAlmacenamiento.setText(String.valueOf(equipoEdicion.getAlmacenamientoGb()));
            txtMesesUso.setText(String.valueOf(equipoEdicion.getMesesUso()));

            if (equipoEdicion instanceof Notebook nb) {
                cmbTipo.setValue("Notebook");
                txtModelo.setText(nb.getModelo());
                chkGarantia.setSelected(nb.isGarantiaVigente());
            } else if (equipoEdicion instanceof Ordenador ord) {
                cmbTipo.setValue("Ordenador");
                chkTarjetaGrafica.setSelected(ord.isTieneTarjetaGrafica());
            }
            actualizarPanelesVisibles();
            actualizarPrecioEnVivo();
        }
    }

    private void actualizarPanelesVisibles() {
        boolean esNotebook = "Notebook".equals(cmbTipo.getValue());
        boxNotebook.setVisible(esNotebook);
        boxNotebook.setManaged(esNotebook);

        boxOrdenador.setVisible(!esNotebook);
        boxOrdenador.setManaged(!esNotebook);
    }

    private void actualizarPrecioEnVivo() {
        int costo;
        if ("Notebook".equals(cmbTipo.getValue())) {
            costo = chkGarantia.isSelected() ? 30000 : 40000;
        } else {
            costo = chkTarjetaGrafica.isSelected() ? 50000 : 35000;
        }
        lblCostoEstimado.setText(String.format("Costo del servicio: $%,d", costo));
    }

    @FXML
    private void onGuardarClick() {
        try {
            String marca = txtMarca.getText();
            int almacenamiento = Integer.parseInt(txtAlmacenamiento.getText().trim());
            int mesesUso = Integer.parseInt(txtMesesUso.getText().trim());

            Equipo equipoAGuardar;
            int idActual = (equipoEdicion != null) ? equipoEdicion.getId() : 0;

            if ("Notebook".equals(cmbTipo.getValue())) {
                String modelo = txtModelo.getText();
                boolean garantia = chkGarantia.isSelected();
                equipoAGuardar = new Notebook(idActual, marca, almacenamiento, mesesUso, modelo, garantia);
            } else {
                boolean tarjetaGrafica = chkTarjetaGrafica.isSelected();
                equipoAGuardar = new Ordenador(idActual, marca, almacenamiento, mesesUso, tarjetaGrafica);
            }

            repository.guardar(equipoAGuardar);
            cerrarVentana();

        } catch (NumberFormatException e) {
            mostrarError("El almacenamiento y los meses de uso deben ser números enteros válidos.");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error al guardar en la base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelarClick() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtMarca.getScene().getWindow();
        stage.close();
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Validación de Formulario");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
