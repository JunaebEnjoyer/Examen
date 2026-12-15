package com.example.tiendafriky.vistas;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class MenuPrincipal {
    public void pantallaMenu(Stage stage) {

        Label titulo = new Label("Tienda Friky");

        Button btnInventario = new Button("Gestionar Inventario");
        Button btnVenta = new Button("Realizar Venta");

        btnInventario.setOnAction(event -> {
            GestionInventario inventario = new GestionInventario();
            inventario.pantallaInventario(stage);
        });

        btnVenta.setOnAction(event -> {
            Venta venta = new Venta();
            venta.pantallaVenta(stage);
        });

        VBox boxPrincipal = new VBox(15,
                titulo,
                btnInventario,
                btnVenta
        );

        Scene scene = new Scene(boxPrincipal, 400, 300);

        stage.setTitle("Tienda Friky - Menu Principal");
        stage.setScene(scene);
        stage.show();
    }

}
