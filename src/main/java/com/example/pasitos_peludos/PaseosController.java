package com.example.pasitos_peludos;

import com.example.pasitos_peludos.dao.MascotaDAO;
import com.example.pasitos_peludos.dao.PaseadorDAO;
import com.example.pasitos_peludos.dao.PaseoDAO;

import com.example.pasitos_peludos.modelo.Mascota;
import com.example.pasitos_peludos.modelo.Paseador;
import com.example.pasitos_peludos.modelo.Paseo;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.collections.FXCollections;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.example.pasitos_peludos.modelo.ServicioPaseo;
import com.example.pasitos_peludos.modelo.PaseoIndividual;
import com.example.pasitos_peludos.modelo.PaseoGrupal;
import com.example.pasitos_peludos.modelo.Descontable;
import com.example.pasitos_peludos.modelo.DescuentoPaseo;

public class PaseosController {

    @FXML
    private ComboBox<Mascota> cmbMascota;

    @FXML
    private ComboBox<Paseador> cmbPaseador;

    @FXML
    private DatePicker dpFecha;

    @FXML
    private TextField txtHora;

    @FXML
    private TextField txtDuracion;

    @FXML
    private TextField txtPrecio;

    @FXML
    private ComboBox<String> cmbTipoPaseo;

    @FXML
    private CheckBox chkDescuento;

    @FXML
    private ComboBox<String> cmbEstado;

    @FXML
    private TableView<Paseo> tablaPaseos;

    @FXML
    private TableColumn<Paseo, Integer> colId;

    @FXML
    private TableColumn<Paseo, String> colTipoPaseo;

    @FXML
    private TableColumn<Paseo, String> colDescuento;

    @FXML
    private TableColumn<Paseo, String> colMascota;

    @FXML
    private TableColumn<Paseo, String> colPaseador;

    @FXML
    private TableColumn<Paseo, String> colFechaHora;

    @FXML
    private TableColumn<Paseo, Integer> colDuracion;

    @FXML
    private TableColumn<Paseo, String> colPrecio;

    @FXML
    private TableColumn<Paseo, String> colEstado;

    private final PaseoDAO paseoDAO = new PaseoDAO();
    private final MascotaDAO mascotaDAO = new MascotaDAO();
    private final PaseadorDAO paseadorDAO = new PaseadorDAO();

    private final DateTimeFormatter formatoFecha =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // Inicializar ventana
    @FXML
    public void initialize() {

        cmbMascota.setItems(
                FXCollections.observableArrayList(
                        mascotaDAO.listar()));

        cmbPaseador.setItems(
                FXCollections.observableArrayList(
                        paseadorDAO.listar()));

        cmbEstado.setItems(
                FXCollections.observableArrayList(
                        "Pendiente",
                        "En curso",
                        "Completado",
                        "Cancelado"));

        cmbEstado.setValue("Pendiente");
        dpFecha.setValue(LocalDate.now());

        cmbTipoPaseo.setItems(
                FXCollections.observableArrayList(
                        "Individual",
                        "Grupal"));

        cmbTipoPaseo.setValue("Individual");
        chkDescuento.setSelected(false);

        colId.setCellValueFactory(dato ->
                new SimpleIntegerProperty(
                        dato.getValue().getIdPaseo()).asObject());

        colMascota.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        obtenerNombreMascota(
                                dato.getValue().getIdMascota())));

        colPaseador.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        obtenerNombrePaseador(
                                dato.getValue().getIdPaseador())));

        colFechaHora.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getFechaHora()
                                .format(formatoFecha)));

        colDuracion.setCellValueFactory(dato ->
                new SimpleIntegerProperty(
                        dato.getValue().getDuracion()).asObject());

        colTipoPaseo.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getTipoPaseo()));

        colDescuento.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().isDescuento()
                                ? "10%" : "Sin descuento"));

        colPrecio.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        "$" + dato.getValue().getPrecio()
                                .stripTrailingZeros()
                                .toPlainString()));

        colEstado.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getEstado()));

        cargarPaseos();

        tablaPaseos.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, anterior, seleccionado) -> {

                    if (seleccionado != null) {
                        mostrarDatos(seleccionado);
                    }
                });
    }

    // Cargar listado de paseos
    private void cargarPaseos() {

        tablaPaseos.setItems(
                FXCollections.observableArrayList(
                        paseoDAO.listar()));
    }

    // Obtener nombre de mascota
    private String obtenerNombreMascota(int id) {

        for (Mascota mascota : cmbMascota.getItems()) {

            if (mascota.getIdMascota() == id) {
                return mascota.getNombre();
            }
        }

        return "ID: " + id;
    }

    // Obtener nombre de paseador
    private String obtenerNombrePaseador(int id) {

        for (Paseador paseador : cmbPaseador.getItems()) {

            if (paseador.getIdPaseador() == id) {
                return paseador.getNombre();
            }
        }

        return "ID: " + id;
    }

    // Obtener datos del formulario
    private Paseo obtenerDatos() {

        if (cmbMascota.getValue() == null
                || cmbPaseador.getValue() == null
                || dpFecha.getValue() == null
                || txtHora.getText().isBlank()
                || txtDuracion.getText().isBlank()
                || cmbTipoPaseo.getValue() == null
                || cmbEstado.getValue() == null) {

            mostrarMensaje("Complete todos los campos.");
            return null;
        }

        try {

            LocalTime hora = LocalTime.parse(
                    txtHora.getText().trim());

            LocalDateTime fechaHora = LocalDateTime.of(
                    dpFecha.getValue(), hora);

            int duracion = Integer.parseInt(
                    txtDuracion.getText().trim());


            ServicioPaseo servicio;

            if ("Individual".equals(cmbTipoPaseo.getValue())) {
                servicio = new PaseoIndividual(duracion);
            } else if ("Grupal".equals(cmbTipoPaseo.getValue())) {
                servicio = new PaseoGrupal(duracion);
            } else {
                mostrarMensaje("Seleccione el tipo de paseo.");
                return null;
            }

            BigDecimal precio = servicio.calcularPrecio();

            if (chkDescuento.isSelected()) {
                Descontable descuento = new DescuentoPaseo();
                precio = descuento.aplicarDescuento(precio);
            }


            if (duracion <= 0 || precio.signum() <= 0) {

                mostrarMensaje(
                        "La duración y el precio deben ser mayores a cero.");

                return null;
            }

            Paseo paseo = new Paseo();

            paseo.setIdMascota(
                    cmbMascota.getValue().getIdMascota());

            paseo.setIdPaseador(
                    cmbPaseador.getValue().getIdPaseador());

            paseo.setFechaHora(fechaHora);
            paseo.setDuracion(duracion);
            paseo.setTipoPaseo(cmbTipoPaseo.getValue());
            paseo.setDescuento(chkDescuento.isSelected());
            paseo.setPrecio(precio);
            paseo.setEstado(cmbEstado.getValue());

            return paseo;

        } catch (RuntimeException e) {

            mostrarMensaje(
                    "Revise los datos. Use hora HH:mm y valores numéricos.");

            return null;
        }
    }
    @FXML
    private void calcularPrecio() {

        try {

            int duracion = Integer.parseInt(
                    txtDuracion.getText().trim());

            if (duracion <= 0) {
                mostrarMensaje(
                        "La duración debe ser mayor a cero.");
                return;
            }

            ServicioPaseo servicio;

            if ("Individual".equals(cmbTipoPaseo.getValue())) {

                servicio = new PaseoIndividual(duracion);

            } else if ("Grupal".equals(cmbTipoPaseo.getValue())) {

                servicio = new PaseoGrupal(duracion);

            } else {
                mostrarMensaje("Seleccione el tipo de paseo.");
                return;
            }

            BigDecimal precio = servicio.calcularPrecio();

            if (chkDescuento.isSelected()) {

                Descontable descuento = new DescuentoPaseo();

                precio = descuento.aplicarDescuento(precio);
            }

            txtPrecio.setText(
                    precio.stripTrailingZeros().toPlainString());

        } catch (NumberFormatException e) {

            mostrarMensaje(
                    "Ingrese una duración válida en minutos.");
        }
    }

    // Registrar paseo
    @FXML
    private void registrar() {

        Paseo paseo = obtenerDatos();

        if (paseo == null) {
            return;
        }

        if (paseoDAO.insertar(paseo)) {

            mostrarMensaje("Paseo registrado correctamente.");
            cargarPaseos();
            limpiar();

        } else {

            mostrarMensaje("Error al registrar paseo.");
        }
    }

    // Actualizar paseo
    @FXML
    private void actualizar() {

        Paseo seleccionado =
                tablaPaseos.getSelectionModel()
                        .getSelectedItem();

        if (seleccionado == null) {

            mostrarMensaje("Seleccione un paseo de la tabla.");
            return;
        }

        Paseo paseo = obtenerDatos();

        if (paseo == null) {
            return;
        }

        paseo.setIdPaseo(seleccionado.getIdPaseo());

        if (paseoDAO.actualizar(paseo)) {

            mostrarMensaje("Paseo actualizado correctamente.");
            cargarPaseos();
            limpiar();

        } else {

            mostrarMensaje("Error al actualizar paseo.");
        }
    }

    // Eliminar paseo
    @FXML
    private void eliminar() {

        Paseo seleccionado =
                tablaPaseos.getSelectionModel()
                        .getSelectedItem();

        if (seleccionado == null) {

            mostrarMensaje("Seleccione un paseo de la tabla.");
            return;
        }

        Alert confirmacion = new Alert(
                Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar paseo");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Está seguro de eliminar este paseo?");

        if (confirmacion.showAndWait()
                .orElse(ButtonType.CANCEL) == ButtonType.OK) {

            if (paseoDAO.eliminar(
                    seleccionado.getIdPaseo())) {

                mostrarMensaje("Paseo eliminado correctamente.");
                cargarPaseos();
                limpiar();

            } else {

                mostrarMensaje("Error al eliminar paseo.");
            }
        }
    }

    // Mostrar datos seleccionados
    private void mostrarDatos(Paseo paseo) {

        for (Mascota mascota : cmbMascota.getItems()) {

            if (mascota.getIdMascota()
                    == paseo.getIdMascota()) {

                cmbMascota.setValue(mascota);
                break;
            }
        }

        for (Paseador paseador : cmbPaseador.getItems()) {

            if (paseador.getIdPaseador()
                    == paseo.getIdPaseador()) {

                cmbPaseador.setValue(paseador);
                break;
            }
        }

        dpFecha.setValue(
                paseo.getFechaHora().toLocalDate());

        txtHora.setText(
                paseo.getFechaHora().toLocalTime()
                        .format(DateTimeFormatter.ofPattern("HH:mm")));

        txtDuracion.setText(
                String.valueOf(paseo.getDuracion()));

        cmbTipoPaseo.setValue(paseo.getTipoPaseo());

        chkDescuento.setSelected(paseo.isDescuento());

        txtPrecio.setText(
                paseo.getPrecio().toPlainString());

        cmbEstado.setValue(paseo.getEstado());
    }

    // Limpiar formulario
    @FXML
    private void limpiar() {

        tablaPaseos.getSelectionModel().clearSelection();

        cmbMascota.setValue(null);
        cmbPaseador.setValue(null);
        dpFecha.setValue(LocalDate.now());

        txtHora.clear();
        txtDuracion.clear();
        txtPrecio.clear();

        cmbTipoPaseo.setValue("Individual");
        chkDescuento.setSelected(false);

        cmbEstado.setValue("Pendiente");
    }

    // Volver al menú principal
    @FXML
    private void volverMenu() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("menu.fxml"));

            Stage stage = (Stage)
                    tablaPaseos.getScene().getWindow();

            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Pasitos Peludos");
            stage.centerOnScreen();

        } catch (Exception e) {

            e.printStackTrace();
            mostrarMensaje("No se pudo volver al menú.");
        }
    }

    // Mostrar mensajes
    private void mostrarMensaje(String mensaje) {

        Alert alerta = new Alert(
                Alert.AlertType.INFORMATION);

        alerta.setTitle("Pasitos Peludos");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}