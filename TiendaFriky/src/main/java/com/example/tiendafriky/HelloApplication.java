package com.example.tiendafriky;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import com.example.tiendafriky.controlador.ConeccionBD;
import java.sql.Connection;
import java.sql.SQLException;
import com.example.tiendafriky.vistas.MenuPrincipal;


public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {

        try (Connection con = ConeccionBD.getConnection()) {

            System.out.println("Conexion exitosa a MySQL");

        } catch (SQLException e) {

            e.printStackTrace();

        }

        MenuPrincipal menu = new MenuPrincipal();
        menu.pantallaMenu(stage);
    }

}
