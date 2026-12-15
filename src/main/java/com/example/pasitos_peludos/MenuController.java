package com.example.pasitos_peludos;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class MenuController {

    @FXML
    private void abrirInicio() {
        mostrarMensaje("Inicio",
                "Bienvenido a Pasitos Peludos");
    }

    @FXML
    private void abrirClientes() {
        try {
            javafx.fxml.FXMLLoader loader =
                    new javafx.fxml.FXMLLoader(
                            getClass().getResource("clientes.fxml")
                    );

            javafx.scene.Parent root = loader.load();

            javafx.stage.Stage ventana =
                    new javafx.stage.Stage();

            ventana.setTitle("Pasitos Peludos - Gestión de clientes");
            ventana.setScene(new javafx.scene.Scene(root));
            ventana.show();

        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void abrirMascotas() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("mascotas.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();

            stage.setTitle(
                    "Pasitos Peludos - Gestión de mascotas"
            );

            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    @FXML
    private void abrirPaseadores() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("paseadores.fxml"));

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();

            stage.setTitle(
                    "Pasitos Peludos - Gestión de paseadores");

            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {

            e.printStackTrace();

            mostrarMensaje("Error",
                    "No se pudo abrir la gestión de paseadores");
        }
    }


    @FXML
    private void abrirPaseos() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("paseos.fxml"));

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();

            stage.setTitle("Pasitos Peludos - Gestión de paseos");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {

            e.printStackTrace();

            mostrarMensaje(
                    "Error",
                    "No se pudo abrir la gestión de paseos");
        }
    }


    @FXML
    private void salir() {
        Platform.exit();
    }

    private void mostrarMensaje(String titulo, String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}