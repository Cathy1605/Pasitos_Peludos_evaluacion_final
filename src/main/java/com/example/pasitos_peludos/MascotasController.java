
package com.example.pasitos_peludos;

import com.example.pasitos_peludos.dao.MascotaDAO;
import com.example.pasitos_peludos.dao.ClienteDAO;
import com.example.pasitos_peludos.modelo.Mascota;
import com.example.pasitos_peludos.modelo.Cliente;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.util.StringConverter;

public class MascotasController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtRaza;

    @FXML
    private TextField txtEdad;

    @FXML
    private ComboBox<String> cmbTamano;

    @FXML
    private ComboBox<Cliente> cmbCliente;

    @FXML
    private TableView<Mascota> tablaMascotas;

    @FXML
    private TableColumn<Mascota, Integer> colId;

    @FXML
    private TableColumn<Mascota, String> colNombre;

    @FXML
    private TableColumn<Mascota, String> colRaza;

    @FXML
    private TableColumn<Mascota, Integer> colEdad;

    @FXML
    private TableColumn<Mascota, String> colTamano;

    @FXML
    private TableColumn<Mascota, String> colCliente;

    private final MascotaDAO mascotaDAO = new MascotaDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();

    @FXML
    public void initialize() {

        cmbTamano.setItems(
                FXCollections.observableArrayList(
                        "Pequeño", "Mediano", "Grande"
                )
        );

        cmbCliente.setItems(
                FXCollections.observableArrayList(
                        clienteDAO.listar()
                )
        );

        cmbCliente.setConverter(new StringConverter<Cliente>() {
            @Override
            public String toString(Cliente cliente) {
                return cliente == null ? "" : cliente.getNombre();
            }

            @Override
            public Cliente fromString(String texto) {
                return null;
            }
        });

        colId.setCellValueFactory(dato ->
                new SimpleIntegerProperty(
                        dato.getValue().getIdMascota()
                ).asObject());

        colNombre.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getNombre()));

        colRaza.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getRaza()));

        colEdad.setCellValueFactory(dato ->
                new SimpleIntegerProperty(
                        dato.getValue().getEdad()
                ).asObject());

        colTamano.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getTamano()));

        colCliente.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        buscarNombreCliente(
                                dato.getValue().getIdCliente()
                        )
                ));

        cargarMascotas();

        tablaMascotas.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, anterior, seleccionada) -> {

                    if (seleccionada != null) {
                        seleccionarMascota(seleccionada);
                    }
                });
    }

    private String buscarNombreCliente(int idCliente) {

        for (Cliente cliente : cmbCliente.getItems()) {
            if (cliente.getIdCliente() == idCliente) {
                return cliente.getNombre();
            }
        }

        return "Cliente ID: " + idCliente;
    }

    private void cargarMascotas() {

        tablaMascotas.setItems(
                FXCollections.observableArrayList(
                        mascotaDAO.listar()
                )
        );
    }

    private boolean validarCampos() {

        if (txtNombre.getText().isBlank()
                || txtRaza.getText().isBlank()
                || txtEdad.getText().isBlank()
                || cmbTamano.getValue() == null
                || cmbCliente.getValue() == null) {

            mostrarMensaje("Complete todos los campos.");
            return false;
        }

        try {
            int edad = Integer.parseInt(txtEdad.getText().trim());

            if (edad < 0) {
                mostrarMensaje("La edad no puede ser negativa.");
                return false;
            }

        } catch (NumberFormatException e) {
            mostrarMensaje("Ingrese una edad válida.");
            return false;
        }

        return true;
    }

    private Mascota obtenerDatos(int idMascota) {

        return new Mascota(
                idMascota,
                cmbCliente.getValue().getIdCliente(),
                txtNombre.getText().trim(),
                txtRaza.getText().trim(),
                Integer.parseInt(txtEdad.getText().trim()),
                cmbTamano.getValue()
        );
    }

    @FXML
    private void registrar() {

        if (!validarCampos()) {
            return;
        }

        Mascota mascota = obtenerDatos(0);

        if (mascotaDAO.registrar(mascota)) {

            mostrarMensaje("Mascota registrada correctamente.");
            cargarMascotas();
            limpiar();

        } else {
            mostrarMensaje("Error al registrar mascota.");
        }
    }

    @FXML
    private void actualizar() {

        Mascota seleccionada =
                tablaMascotas.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mostrarMensaje("Seleccione una mascota de la tabla.");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        Mascota mascota =
                obtenerDatos(seleccionada.getIdMascota());

        if (mascotaDAO.actualizar(mascota)) {

            mostrarMensaje("Mascota actualizada correctamente.");
            cargarMascotas();
            limpiar();

        } else {
            mostrarMensaje("Error al actualizar mascota.");
        }
    }

    @FXML
    private void eliminar() {

        Mascota seleccionada =
                tablaMascotas.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mostrarMensaje("Seleccione una mascota de la tabla.");
            return;
        }

        Alert confirmacion =
                new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar mascota");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Está seguro de eliminar esta mascota?"
        );

        if (confirmacion.showAndWait()
                .orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return;
        }

        if (mascotaDAO.eliminar(seleccionada.getIdMascota())) {

            mostrarMensaje("Mascota eliminada correctamente.");
            cargarMascotas();
            limpiar();

        } else {
            mostrarMensaje("Error al eliminar mascota.");
        }
    }

    private void seleccionarMascota(Mascota mascota) {

        txtNombre.setText(mascota.getNombre());
        txtRaza.setText(mascota.getRaza());
        txtEdad.setText(String.valueOf(mascota.getEdad()));
        cmbTamano.setValue(mascota.getTamano());

        cmbCliente.getSelectionModel().clearSelection();

        for (Cliente cliente : cmbCliente.getItems()) {

            if (cliente.getIdCliente() == mascota.getIdCliente()) {

                cmbCliente.setValue(cliente);
                break;
            }
        }
    }

    @FXML
    private void limpiar() {

        tablaMascotas.getSelectionModel().clearSelection();

        txtNombre.clear();
        txtRaza.clear();
        txtEdad.clear();

        cmbTamano.getSelectionModel().clearSelection();
        cmbCliente.getSelectionModel().clearSelection();

        txtNombre.requestFocus();
    }

    @FXML
    private void volverMenu(ActionEvent event) {

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.close();
    }

    private void mostrarMensaje(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Pasitos Peludos");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
