package com.jhonysiystem.metodosordenamiento.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class MenuController {

    @FXML
    void onOrdenamientos(ActionEvent event) {
        try {
            cambiarVista(event, "ordenamientos-view.fxml", "Ordenamientos");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void onRegresar(ActionEvent event) {
        try {
            cambiarVista(event, "bienvenida-view.fxml", "Métodos de Ordenamiento");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void cambiarVista(ActionEvent event, String fxml, String titulo) throws IOException {

        URL location = getClass().getResource("/com/jhonysiystem/metodosordenamiento/" + fxml);

        if (location == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("No se encontró el archivo: " + fxml);
            alert.setContentText("Revisa que exista en:\n"
                    + "src/main/resources/com/jhonysiystem/metodosordenamiento/" + fxml);
            alert.showAndWait();
            return;
        }

        FXMLLoader fxmlLoader = new FXMLLoader(location);
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle(titulo);
        stage.setScene(scene);
        stage.show();
    }
}
