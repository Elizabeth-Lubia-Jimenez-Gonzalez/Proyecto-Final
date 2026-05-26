package com.lubiasystem.projectshoestorearchives.controller;

import com.lubiasystem.projectshoestorearchives.utilidades.FileService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import java.util.List;
import java.io.IOException;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.event.ActionEvent;

public class InventoryController {

    @FXML
    private ListView<String> listaDestino;
    @FXML
    private Label lblConteo;
    @FXML
    private Label lblSumaDinero;

    @FXML
    public void initialize() {
        try {
            List<String> datosGuardados = FileService.leerArchivo();
            listaDestino.getItems().addAll(datosGuardados);
            actualizarContadores(datosGuardados);
        } catch (IOException e) {
            System.err.println("The inventory could not be loaded: " + e.getMessage());
        }
    }
    private void actualizarContadores(List<String> datos) {
        double sumaTotal = 0;
        int totalZapatos = datos.size();
        for (String linea : datos) {
            try {
                if (linea.contains("$")) {
                    String precioTexto = linea.substring(linea.lastIndexOf("$") + 1).trim();
                    sumaTotal += Double.parseDouble(precioTexto.replace(",", ""));
                }
            } catch (Exception e) {
            }
        }
        lblConteo.setText("Total shoes: " + totalZapatos);
        lblSumaDinero.setText(String.format("Total sales: $%.2f", sumaTotal));
    }
        @FXML
    void onCerrar() {
        Stage stage = (Stage) listaDestino.getScene().getWindow();
        stage.close();
    }

    @FXML
    void onLimpiarHistorial(ActionEvent event) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirm deletion");
        alerta.setHeaderText("¿Are you sure?");
        alerta.setContentText("All history from the permanent file will be deleted.");

        if (alerta.showAndWait().get() == ButtonType.OK) {
            try {
                FileService.borrarArchivo();
                listaDestino.getItems().clear();

            } catch (IOException e) {
                System.err.println("The file could not be deleted: " + e.getMessage());
            }
        }
    }
}






