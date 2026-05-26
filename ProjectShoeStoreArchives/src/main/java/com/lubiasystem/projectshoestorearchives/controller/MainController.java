package com.lubiasystem.projectshoestorearchives.controller;

import com.lubiasystem.projectshoestorearchives.clases.*;
import com.lubiasystem.projectshoestorearchives.utilidades.FileService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;
import javax.swing.JPasswordField;
import javax.swing.JOptionPane;

public class MainController {
    @FXML
    private ComboBox<String> comboTipos;
    @FXML
    private Label lblMensaje;
    @FXML
    private ListView<ShoeStore> listaZapateria;
    @FXML
    private TextField txtMarca;
    @FXML
    private TextField txtPrecio;

    @FXML
    public void initialize() {
        comboTipos.getItems().addAll("Sneakers", "Boots", "Sandals", "Dress Shoes");
    }

    @FXML
    void onAbrir(ActionEvent event) {
        JPasswordField campoPassword = new JPasswordField();
        // ESTO HACE QUE EL CURSOR APAREZCA AUTOMÁTICAMENTE
        campoPassword.addAncestorListener(new javax.swing.event.AncestorListener() {
            @Override
            public void ancestorAdded(javax.swing.event.AncestorEvent event) {
                campoPassword.requestFocusInWindow();
            }
            @Override public void ancestorRemoved(javax.swing.event.AncestorEvent event) {
            }
            @Override public void ancestorMoved(javax.swing.event.AncestorEvent event) {
            }
        });
        int opcion = JOptionPane.showConfirmDialog(null, campoPassword, "Security: Password entered",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (opcion == JOptionPane.OK_OPTION) {
            String passwordIngresada = new String(campoPassword.getPassword());
            if (passwordIngresada.equals(FileService.obtenerPassword())) {
                try {
                    listaZapateria.getItems().clear();
                    java.util.List<String> lineas = FileService.leerArchivo();
                    lblMensaje.setText("History loaded automatically");
                    abrirVentanaInventario();
                    lineas.forEach(System.out::println);
                } catch (Exception e) {
                    lblMensaje.setText("Read error:" + e.getMessage());
                }
            } else {
                JOptionPane.showMessageDialog(null, "Incorrect password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    @FXML
    void onAgregar(ActionEvent event) {
        try {
            String marca = txtMarca.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            String tipo = comboTipos.getValue();

            if (tipo == null || marca.isEmpty()) {
                lblMensaje.setText("Fill in all fields");
                return;
            }
            ShoeStore nuevo;
            switch (tipo) {
                case "Sneakers":
                    nuevo = new Sneakers(marca, precio);
                    break;
                case "Boots":
                    nuevo = new Boots(marca, precio);
                    break;
                case "Sandals":
                    nuevo = new Sandals(marca, precio);
                    break;
                case "Dress shoes":
                    nuevo = new DressShoes(marca, precio);
                    break;
                default:
                    return;
            }
            listaZapateria.getItems().add(nuevo);
            FileService.guardarUno(nuevo);
            lblMensaje.setText("¡Saved to files!");

        } catch (NumberFormatException e) {
            lblMensaje.setText("Error: Price must be a number.");
        } catch (IOException e) {
            lblMensaje.setText(e.getMessage());
        }
    }
    private void abrirVentanaInventario() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/lubiasystem/projectshoestorearchives/inventory-view.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();
            stage.setTitle("Protected inventory");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            lblMensaje.setText("Error loading view.");
        }
    }
}



