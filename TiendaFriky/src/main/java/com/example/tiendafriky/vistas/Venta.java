package com.example.tiendafriky.vistas;

import com.example.tiendafriky.modelo.Producto;
import com.example.tiendafriky.modelo.Videojuego;
import com.example.tiendafriky.modelo.Consola;
import com.example.tiendafriky.modelo.Accesorio;
import com.example.tiendafriky.controlador.ConeccionBD;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Venta {

    public void pantallaVenta(Stage stage) {

        Label titulo = new Label("Realizar Venta");

        ObservableList<Producto> listaProductos =
                FXCollections.observableArrayList();

        TableView<Producto> tabla = new TableView<>();

        TableColumn<Producto, Integer> colId =
                new TableColumn<>("ID");

        colId.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getId()));

        TableColumn<Producto, String> colNombre =
                new TableColumn<>("Nombre");

        colNombre.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getNombre()));

        TableColumn<Producto, Integer> colPrecio =
                new TableColumn<>("Precio");

        colPrecio.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getPrecio()));

        TableColumn<Producto, Integer> colStock =
                new TableColumn<>("Stock");

        colStock.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getStock()));

        TableColumn<Producto, String> colTipo =
                new TableColumn<>("Tipo");

        colTipo.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getTipoProducto()));

        tabla.getColumns().addAll(
                colId,
                colNombre,
                colPrecio,
                colStock,
                colTipo
        );

        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        cargarProductos(listaProductos);

        tabla.setItems(listaProductos);

        Label lblCantidad = new Label("Cantidad a vender");
        TextField txtCantidad = new TextField();

        Label lblTotal = new Label("Total: $0");
        Label lblMensaje = new Label("");

        Button btnVender = new Button("Realizar Venta");
        Button btnVolver = new Button("Volver");

        btnVender.setOnAction(event -> {

            Producto p = tabla.getSelectionModel().getSelectedItem();

            if (p == null) {
                lblMensaje.setText("Seleccione un producto");
                return;
            }

            int cantidad;

            try {
                cantidad = Integer.parseInt(txtCantidad.getText());

            } catch (IllegalArgumentException e) {

                lblMensaje.setText("Ingrese una cantidad numerica");
                return;

            }

            if (cantidad <= 0) {
                lblMensaje.setText("Ingrese una cantidad mayor a cero");
                return;
            }

            int stockAnterior = p.getStock();

            try (Connection con = ConeccionBD.getConnection()) {

                String sql = "SELECT * FROM producto WHERE id = ?";

                PreparedStatement pst = con.prepareStatement(sql);

                pst.setString(1, String.valueOf(p.getId()));

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {

                    stockAnterior = rs.getInt("stock");

                    p.setStock(stockAnterior);
                    p.setPrecio(rs.getInt("precio"));

                    if (p.vender(cantidad)) {

                        sql = "UPDATE producto SET stock = ? WHERE id = ?";

                        pst = con.prepareStatement(sql);

                        pst.setString(1, String.valueOf(p.getStock()));
                        pst.setString(2, String.valueOf(p.getId()));

                        if (pst.executeUpdate() > 0) {

                            int total = p.getPrecio() * cantidad;

                            lblTotal.setText("Total: $" + total);
                            lblMensaje.setText("Venta realizada correctamente");

                            tabla.getItems().clear();

                            cargarProductos(listaProductos);

                            tabla.setItems(listaProductos);

                            txtCantidad.setText("");

                        } else {

                            p.setStock(stockAnterior);
                            lblMensaje.setText("No se pudo realizar la venta");

                        }

                    } else {

                        lblMensaje.setText("Stock insuficiente");

                        tabla.getItems().clear();
                        cargarProductos(listaProductos);
                        tabla.setItems(listaProductos);

                    }

                } else {

                    lblMensaje.setText("Producto no encontrado");

                }

            } catch (SQLException e) {

                p.setStock(stockAnterior);
                lblMensaje.setText(e.getMessage());

            }
        });

        btnVolver.setOnAction(event -> {

            MenuPrincipal menu = new MenuPrincipal();
            menu.pantallaMenu(stage);

        });

        VBox boxTabla = new VBox(10,
                titulo,
                tabla,
                btnVolver
        );

        VBox boxVenta = new VBox(10,
                lblCantidad,
                txtCantidad,
                btnVender,
                lblTotal,
                lblMensaje
        );

        HBox boxPrincipal = new HBox(20,
                boxTabla,
                boxVenta
        );

        Scene scene = new Scene(boxPrincipal, 900, 450);

        stage.setTitle("Tienda Friky - Ventas");
        stage.setScene(scene);
        stage.show();
    }

    private void cargarProductos(ObservableList<Producto> listaProductos) {

        try (Connection con = ConeccionBD.getConnection()) {

            String sql = "SELECT * FROM producto";

            PreparedStatement pst = con.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                String tipo = rs.getString("tipo_producto");

                if (tipo.equals("Videojuego")) {

                    listaProductos.add(new Videojuego(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getInt("precio"),
                            rs.getInt("stock"),
                            rs.getString("clasificacion"),
                            rs.getString("genero"),
                            rs.getString("plataforma")
                    ));

                } else if (tipo.equals("Consola")) {

                    listaProductos.add(new Consola(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getInt("precio"),
                            rs.getInt("stock"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getString("almacenamiento")
                    ));

                } else if (tipo.equals("Accesorio")) {

                    listaProductos.add(new Accesorio(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getInt("precio"),
                            rs.getInt("stock"),
                            rs.getString("marca"),
                            rs.getString("tipo_accesorio"),
                            rs.getString("compatibilidad")
                    ));

                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}