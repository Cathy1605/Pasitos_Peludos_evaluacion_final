
package com.example.pasitos_peludos;

import com.example.pasitos_peludos.dao.PaseadorDAO;
import com.example.pasitos_peludos.modelo.Paseador;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.stage.Stage;

public class PaseadoresController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtTelefono;

    @FXML
    private TextField txtCorreo;

    @FXML
    private ComboBox<String> cmbDisponible;

    @FXML
    private TableView<Paseador> tablaPaseadores;

    @FXML
    private TableColumn<Paseador, Integer> colId;

    @FXML
    private TableColumn<Paseador, String> colNombre;

    @FXML
    private TableColumn<Paseador, String> colTelefono;

    @FXML
    private TableColumn<Paseador, String> colCorreo;

    @FXML
    private TableColumn<Paseador, String> colDisponible;

    private final PaseadorDAO dao = new PaseadorDAO();

    @FXML
    public void initialize() {

        cmbDisponible.getItems().setAll(
                "Disponible", "No disponible"
        );

        cmbDisponible.setValue("Disponible");

        colId.setCellValueFactory(dato ->
                new SimpleIntegerProperty(
                        dato.getValue().getIdPaseador()
                ).asObject());

        colNombre.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getNombre()));

        colTelefono.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getTelefono()));

        colCorreo.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getCorreo()));

        colDisponible.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().isDisponible()
                                ? "Disponible"
                                : "No disponible"));

        cargarPaseadores();

        tablaPaseadores.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, anterior, seleccionado) -> {

                    if (seleccionado != null) {

                        txtNombre.setText(
                                seleccionado.getNombre());

                        txtTelefono.setText(
                                seleccionado.getTelefono());

                        txtCorreo.setText(
                                seleccionado.getCorreo());

                        cmbDisponible.setValue(
                                seleccionado.isDisponible()
                                        ? "Disponible"
                                        : "No disponible");
                    }
                });
    }

    private void cargarPaseadores() {
        tablaPaseadores.getItems().setAll(dao.listar());
    }

    @FXML
    private void registrar() {

        if (!validarCampos()) {
            return;
        }

        Paseador paseador = new Paseador();

        paseador.setNombre(txtNombre.getText().trim());
        paseador.setTelefono(txtTelefono.getText().trim());
        paseador.setCorreo(txtCorreo.getText().trim());

        paseador.setDisponible(
                "Disponible".equals(cmbDisponible.getValue()));

        if (dao.insertar(paseador)) {

            cargarPaseadores();
            limpiar();
            mostrarMensaje("Paseador registrado correctamente.");

        } else {

            mostrarMensaje("Error al registrar paseador.");
        }
    }

    @FXML
    private void actualizar() {

        Paseador seleccionado = tablaPaseadores
                .getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Seleccione un paseador.");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        Paseador paseador = new Paseador(
                seleccionado.getIdPaseador(),
                txtNombre.getText().trim(),
                txtTelefono.getText().trim(),
                txtCorreo.getText().trim(),
                "Disponible".equals(cmbDisponible.getValue())
        );

        if (dao.actualizar(paseador)) {

            cargarPaseadores();
            limpiar();
            mostrarMensaje("Paseador actualizado correctamente.");

        } else {

            mostrarMensaje("Error al actualizar paseador.");
        }
    }

    @FXML
    private void eliminar() {

        Paseador seleccionado = tablaPaseadores
                .getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Seleccione un paseador.");
            return;
        }

        Alert confirmacion = new Alert(
                Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar paseador");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Está seguro de eliminar este paseador?");

        if (confirmacion.showAndWait()
                .orElse(ButtonType.CANCEL) == ButtonType.OK) {

            if (dao.eliminar(seleccionado.getIdPaseador())) {

                cargarPaseadores();
                limpiar();
                mostrarMensaje("Paseador eliminado correctamente.");

            } else {

                mostrarMensaje(
                        "No se pudo eliminar el paseador. "
                                + "Revise si tiene paseos asociados.");
            }
        }
    }

    @FXML
    private void limpiar() {

        tablaPaseadores.getSelectionModel().clearSelection();

        txtNombre.clear();
        txtTelefono.clear();
        txtCorreo.clear();

        cmbDisponible.setValue("Disponible");

        txtNombre.requestFocus();
    }

    private boolean validarCampos() {

        if (txtNombre.getText().isBlank()
                || txtTelefono.getText().isBlank()
                || txtCorreo.getText().isBlank()
                || cmbDisponible.getValue() == null) {

            mostrarMensaje("Complete todos los campos.");
            return false;
        }

        if (!txtTelefono.getText().trim()
                .matches("\\+?[0-9]{8,15}")) {

            mostrarMensaje("Ingrese un teléfono válido.");
            return false;
        }

        if (!txtCorreo.getText().trim()
                .matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            mostrarMensaje("Ingrese un correo válido.");
            return false;
        }

        return true;
    }

    @FXML
    private void volverMenu() {

        Stage stage = (Stage) tablaPaseadores
                .getScene().getWindow();

        stage.close();
    }

    private void mostrarMensaje(String mensaje) {

        Alert alerta = new Alert(
                Alert.AlertType.INFORMATION);

        alerta.setTitle("Pasitos Peludos");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
