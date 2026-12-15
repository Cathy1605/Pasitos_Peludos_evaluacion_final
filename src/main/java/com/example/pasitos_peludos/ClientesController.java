
package com.example.pasitos_peludos;

import com.example.pasitos_peludos.dao.ClienteDAO;
import com.example.pasitos_peludos.modelo.Cliente;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.stage.Stage;

public class ClientesController {

    // Campos del formulario
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCorreo;
    @FXML private TextField txtDireccion;

    // Tabla de clientes
    @FXML private TableView<Cliente> tablaClientes;

    @FXML private TableColumn<Cliente, Integer> colId;
    @FXML private TableColumn<Cliente, String> colNombre;
    @FXML private TableColumn<Cliente, String> colTelefono;
    @FXML private TableColumn<Cliente, String> colCorreo;
    @FXML private TableColumn<Cliente, String> colDireccion;

    private final ClienteDAO clienteDAO = new ClienteDAO();

    // Inicializar interfaz
    @FXML
    public void initialize() {

        colId.setCellValueFactory(c ->
                new SimpleIntegerProperty(
                        c.getValue().getIdCliente()).asObject());

        colNombre.setCellValueFactory(c ->
                new SimpleStringProperty(
                        c.getValue().getNombre()));

        colTelefono.setCellValueFactory(c ->
                new SimpleStringProperty(
                        c.getValue().getTelefono()));

        colCorreo.setCellValueFactory(c ->
                new SimpleStringProperty(
                        c.getValue().getCorreo()));

        colDireccion.setCellValueFactory(c ->
                new SimpleStringProperty(
                        c.getValue().getDireccion()));

        cargarClientes();

        tablaClientes.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, anterior, cliente) -> {

                    if (cliente != null) {

                        txtNombre.setText(cliente.getNombre());
                        txtTelefono.setText(cliente.getTelefono());
                        txtCorreo.setText(cliente.getCorreo());
                        txtDireccion.setText(cliente.getDireccion());
                    }
                });
    }

    // Cargar clientes desde MySQL
    private void cargarClientes() {

        tablaClientes.getItems().setAll(clienteDAO.listar());
    }

    // Validar campos del formulario
    private boolean validarCampos() {

        if (txtNombre.getText().isBlank()
                || txtTelefono.getText().isBlank()) {

            mostrarMensaje("Complete el nombre y teléfono.");
            return false;
        }

        // Validar teléfono
        String telefono = txtTelefono.getText().trim();

        if (!telefono.matches("(\\+56)?[0-9]{9}")) {

            mostrarMensaje("Ingrese un teléfono válido.");
            return false;
        }

        // Validar correo electrónico
        String correo = txtCorreo.getText().trim();

        if (!correo.isEmpty()
                && !correo.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            mostrarMensaje("Ingrese un correo electrónico válido.");
            return false;
        }

        return true;
    }

    // Completar datos del objeto Cliente
    private void completarDatos(Cliente cliente) {

        cliente.setNombre(txtNombre.getText().trim());

        cliente.setTelefono(txtTelefono.getText().trim());

        cliente.setCorreo(
                txtCorreo.getText().isBlank()
                        ? null : txtCorreo.getText().trim());

        cliente.setDireccion(txtDireccion.getText().trim());
    }

    // CREATE: Registrar cliente
    @FXML
    private void registrar() {

        if (!validarCampos()) {
            return;
        }

        Cliente cliente = new Cliente();

        completarDatos(cliente);

        if (clienteDAO.registrar(cliente)) {

            cargarClientes();
            limpiar();

            mostrarMensaje(
                    "Cliente registrado correctamente.");

        } else {

            mostrarMensaje("Error al registrar cliente.");
        }
    }

    // UPDATE: Actualizar cliente
    @FXML
    private void actualizar() {

        Cliente cliente = tablaClientes
                .getSelectionModel().getSelectedItem();

        if (cliente == null) {

            mostrarMensaje("Seleccione un cliente.");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        Cliente actualizado = new Cliente();

        actualizado.setIdCliente(cliente.getIdCliente());

        completarDatos(actualizado);

        if (clienteDAO.actualizar(actualizado)) {

            cargarClientes();
            limpiar();

            mostrarMensaje(
                    "Cliente actualizado correctamente.");

        } else {

            mostrarMensaje("Error al actualizar cliente.");
        }
    }

    // DELETE: Eliminar cliente
    @FXML
    private void eliminar() {

        Cliente cliente = tablaClientes
                .getSelectionModel().getSelectedItem();

        if (cliente == null) {

            mostrarMensaje("Seleccione un cliente.");
            return;
        }

        Alert confirmacion = new Alert(
                Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar cliente");

        confirmacion.setHeaderText(
                "Confirmar eliminación");

        confirmacion.setContentText(
                "¿Desea eliminar al cliente seleccionado?");

        if (confirmacion.showAndWait()
                .orElse(ButtonType.CANCEL) == ButtonType.OK) {

            if (clienteDAO.eliminar(cliente.getIdCliente())) {

                cargarClientes();
                limpiar();

                mostrarMensaje(
                        "Cliente eliminado correctamente.");

            } else {

                mostrarMensaje(
                        "No se pudo eliminar el cliente. "
                                + "Puede tener mascotas asociadas.");
            }
        }
    }

    // Limpiar formulario
    @FXML
    private void limpiar() {

        tablaClientes.getSelectionModel().clearSelection();

        txtNombre.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        txtDireccion.clear();
    }

    // Volver al menú principal
    @FXML
    private void volverMenu() {

        Stage ventana = (Stage) txtNombre
                .getScene().getWindow();

        ventana.close();
    }

    // Mostrar mensajes al usuario
    private void mostrarMensaje(String mensaje) {

        Alert alerta = new Alert(
                Alert.AlertType.INFORMATION);

        alerta.setTitle("Pasitos Peludos");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
