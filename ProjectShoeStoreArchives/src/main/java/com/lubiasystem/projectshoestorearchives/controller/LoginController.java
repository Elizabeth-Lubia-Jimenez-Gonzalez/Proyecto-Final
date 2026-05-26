package com.lubiasystem.projectshoestorearchives.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.event.ActionEvent;

public class LoginController {
    @FXML
    private PasswordField txtPassword;
    @FXML
    private TextField txtUserName;

    @FXML
    void onGetInto(ActionEvent event) {
        String userName = txtUserName.getText();
        String password = txtPassword.getText();

        if (userName.equals("Registro") && password.equals("1234")) {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/lubiasystem/projectshoestorearchives/main-view.fxml"));
                Scene scene = new Scene(fxmlLoader.load(), 600, 500);
                Stage stagePrincipal = new Stage();
                stagePrincipal.setTitle("Shoe Store Inventory System");
                stagePrincipal.setScene(scene);
                stagePrincipal.show();
                Stage stageLogin = (Stage) txtUserName.getScene().getWindow();
                stageLogin.close();

            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Access Error");
            alert.setHeaderText(null);
            alert.setContentText("Incorrect username or password. Please try again..");
            alert.showAndWait();
        }
    }
}

