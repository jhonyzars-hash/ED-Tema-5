package com.jhonysiystem.metodosordenamiento.controller;

import com.jhonysiystem.metodosordenamiento.funciones.Ordenamientos;
import com.jhonysiystem.metodosordenamiento.funciones.UtilArreglos;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class OrdenamientosController {

    @FXML
    private TextField txtNumeros;

    @FXML
    private ChoiceBox<String> cbMetodo;

    @FXML
    private TextArea txtSalida;

    @FXML
    public void initialize() {
        cbMetodo.getItems().addAll(
                "Burbuja",
                "Selección",
                "Inserción",
                "Merge Sort",
                "Quick Sort"
        );
        cbMetodo.setValue("Burbuja");
    }

    @FXML
    void onOrdenar(ActionEvent event) {
        String texto = txtNumeros.getText();

        if (texto == null || texto.trim().isEmpty()) {
            mostrarError("Faltan datos", "Escribe números separados por coma.");
            return;
        }

        int[] arreglo;
        try {
            arreglo = UtilArreglos.parsear(texto);
        } catch (NumberFormatException e) {
            mostrarError("Formato incorrecto", "Revisa que solo haya números y comas.");
            return;
        }

        String metodo = cbMetodo.getValue();
        if (metodo == null) {
            metodo = "Burbuja";
        }

        int[] ordenado;

        if (metodo.equals("Burbuja")) {
            ordenado = Ordenamientos.burbuja(arreglo);
        } else if (metodo.equals("Selección")) {
            ordenado = Ordenamientos.seleccion(arreglo);
        } else if (metodo.equals("Inserción")) {
            ordenado = Ordenamientos.insercion(arreglo);
        } else if (metodo.equals("Merge Sort")) {
            ordenado = Ordenamientos.mergeSort(arreglo);
        } else {
            // AQUÍ estaba tu detalle: debe ser Ordenamientos (con mayúscula)
            ordenado = Ordenamientos.quickSort(arreglo);
        }

        txtSalida.appendText("Método: " + metodo + "\n");
        txtSalida.appendText("Original: " + UtilArreglos.aTexto(arreglo) + "\n");
        txtSalida.appendText("Ordenado: " + UtilArreglos.aTexto(ordenado) + "\n\n");
    }

    @FXML
    void onLimpiar(ActionEvent event) {
        txtSalida.clear();
    }

    @FXML
    void onRegresar(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(
                "/com/jhonysiystem/metodosordenamiento/menu-view.fxml"
        ));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Menú principal");
        stage.setScene(scene);
        stage.show();
    }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
