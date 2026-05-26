module com.lubiasystem.projectshoestorearchives {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.lubiasystem.projectshoestorearchives to javafx.fxml;
    opens com.lubiasystem.projectshoestorearchives.controller to javafx.fxml;
    opens com.lubiasystem.projectshoestorearchives.clases to javafx.base;
    exports com.lubiasystem.projectshoestorearchives.controller;
    exports com.lubiasystem.projectshoestorearchives;
}