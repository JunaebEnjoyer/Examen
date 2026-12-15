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
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

public class GestionInventario {

    public void pantallaInventario(Stage stage) {

        Label titulo = new Label("Gestion de Inventario");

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
                new TableColumn<>("Tipo de Producto");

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

        tabla.setItems(listaProductos);

        Label lblId = new Label("ID");
        TextField txtId = new TextField();
        txtId.setDisable(true);

        Label lblNombre = new Label("Nombre");
        TextField txtNombre = new TextField();

        Label lblPrecio = new Label("Precio");
        TextField txtPrecio = new TextField();

        Label lblStock = new Label("Stock");
        TextField txtStock = new TextField();

        Label lblTipo = new Label("Tipo de Producto");
        TextField txtTipo = new TextField();

        Label lblClasificacion = new Label("Clasificacion");
        TextField txtClasificacion = new TextField();

        Label lblGenero = new Label("Genero");
        TextField txtGenero = new TextField();

        Label lblPlataforma = new Label("Plataforma");
        TextField txtPlataforma = new TextField();

        Label lblMarca = new Label("Marca");
        TextField txtMarca = new TextField();

        Label lblModelo = new Label("Modelo");
        TextField txtModelo = new TextField();

        Label lblAlmacenamiento = new Label("Almacenamiento");
        TextField txtAlmacenamiento = new TextField();

        Label lblTipoAccesorio = new Label("Tipo de Accesorio");
        TextField txtTipoAccesorio = new TextField();

        Label lblCompatibilidad = new Label("Compatibilidad");
        TextField txtCompatibilidad = new TextField();

        Button btnNuevo = new Button("Nuevo");
        Button btnGuardar = new Button("Guardar");
        Label lblMensaje = new Label("");

        btnGuardar.setOnAction(event -> {
            if (txtNombre.getText().trim().isEmpty()) {
                lblMensaje.setText("Ingrese el nombre del producto");
                return;
            }

            try {

                int precio = Integer.parseInt(txtPrecio.getText());
                int stock = Integer.parseInt(txtStock.getText());

                if (precio <= 0) {
                    lblMensaje.setText("El precio debe ser mayor a cero");
                    return;
                }

                if (stock < 0) {
                    lblMensaje.setText("El stock no puede ser negativo");
                    return;
                }

            } catch (IllegalArgumentException e) {
                lblMensaje.setText("Ingrese valores numericos en precio y stock");
                return;
            }

            String tipo = txtTipo.getText();
            String sql = "";

            if (tipo.equals("Videojuego")) {

                sql = "INSERT INTO producto (nombre, precio, stock, tipo_producto, clasificacion, genero, plataforma) VALUES (?, ?, ?, ?, ?, ?, ?)";

            } else if (tipo.equals("Consola")) {

                sql = "INSERT INTO producto (nombre, precio, stock, tipo_producto, marca, modelo, almacenamiento) VALUES (?, ?, ?, ?, ?, ?, ?)";

            } else if (tipo.equals("Accesorio")) {

                sql = "INSERT INTO producto (nombre, precio, stock, tipo_producto, marca, tipo_accesorio, compatibilidad) VALUES (?, ?, ?, ?, ?, ?, ?)";

            } else {

                lblMensaje.setText("Tipo de producto incorrecto");
                return;

            }

            try (Connection con = ConeccionBD.getConnection()) {

                PreparedStatement pst = con.prepareStatement(sql);

                pst.setString(1, txtNombre.getText());
                pst.setString(2, txtPrecio.getText());
                pst.setString(3, txtStock.getText());
                pst.setString(4, tipo);

                if (tipo.equals("Videojuego")) {

                    pst.setString(5, txtClasificacion.getText());
                    pst.setString(6, txtGenero.getText());
                    pst.setString(7, txtPlataforma.getText());

                } else if (tipo.equals("Consola")) {

                    pst.setString(5, txtMarca.getText());
                    pst.setString(6, txtModelo.getText());
                    pst.setString(7, txtAlmacenamiento.getText());

                } else if (tipo.equals("Accesorio")) {

                    pst.setString(5, txtMarca.getText());
                    pst.setString(6, txtTipoAccesorio.getText());
                    pst.setString(7, txtCompatibilidad.getText());

                }

                pst.executeUpdate();

                System.out.println("Producto guardado correctamente");

                pantallaInventario(stage);

            } catch (SQLException e) {
                lblMensaje.setText(e.getMessage());
            }
        });
        btnNuevo.setOnAction(event -> {
            pantallaInventario(stage);
        });
        Button btnModificar = new Button("Modificar");
        Button btnEliminar = new Button("Eliminar");

        tabla.setOnMouseClicked(event -> {

            Producto p = tabla.getSelectionModel().getSelectedItem();

            if (p == null) {
                return;
            }

            txtId.setText(String.valueOf(p.getId()));
            txtNombre.setText(p.getNombre());
            txtPrecio.setText(String.valueOf(p.getPrecio()));
            txtStock.setText(String.valueOf(p.getStock()));
            txtTipo.setText(p.getTipoProducto());

            txtTipo.setDisable(true);

            txtClasificacion.setText("");
            txtGenero.setText("");
            txtPlataforma.setText("");
            txtMarca.setText("");
            txtModelo.setText("");
            txtAlmacenamiento.setText("");
            txtTipoAccesorio.setText("");
            txtCompatibilidad.setText("");

            try (Connection con = ConeccionBD.getConnection()) {

                String sql = "SELECT * FROM producto WHERE id = ?";

                PreparedStatement pst = con.prepareStatement(sql);

                pst.setString(1, txtId.getText());

                ResultSet rs = pst.executeQuery();

                while (rs.next()) {

                    if (p.getTipoProducto().equals("Videojuego")) {

                        txtClasificacion.setText(rs.getString("clasificacion"));
                        txtGenero.setText(rs.getString("genero"));
                        txtPlataforma.setText(rs.getString("plataforma"));

                    } else if (p.getTipoProducto().equals("Consola")) {

                        txtMarca.setText(rs.getString("marca"));
                        txtModelo.setText(rs.getString("modelo"));
                        txtAlmacenamiento.setText(rs.getString("almacenamiento"));

                    } else if (p.getTipoProducto().equals("Accesorio")) {

                        txtMarca.setText(rs.getString("marca"));
                        txtTipoAccesorio.setText(rs.getString("tipo_accesorio"));
                        txtCompatibilidad.setText(rs.getString("compatibilidad"));

                    }
                }

            } catch (SQLException e) {
                lblMensaje.setText(e.getMessage());
            }
        });

        btnModificar.setOnAction(event -> {
            if (txtNombre.getText().trim().isEmpty()) {
                lblMensaje.setText("Ingrese el nombre del producto");
                return;
            }

            try {

                int precio = Integer.parseInt(txtPrecio.getText());
                int stock = Integer.parseInt(txtStock.getText());

                if (precio <= 0) {
                    lblMensaje.setText("El precio debe ser mayor a cero");
                    return;
                }

                if (stock < 0) {
                    lblMensaje.setText("El stock no puede ser negativo");
                    return;
                }

            } catch (IllegalArgumentException e) {
                lblMensaje.setText("Ingrese valores numericos en precio y stock");
                return;
            }

            Producto p = tabla.getSelectionModel().getSelectedItem();

            if (p == null) {
                lblMensaje.setText("Seleccione un producto");
                return;
            }

            String tipo = p.getTipoProducto();
            String sql = "";

            if (tipo.equals("Videojuego")) {

                sql = "UPDATE producto SET nombre = ?, precio = ?, stock = ?, clasificacion = ?, genero = ?, plataforma = ? WHERE id = ?";

            } else if (tipo.equals("Consola")) {

                sql = "UPDATE producto SET nombre = ?, precio = ?, stock = ?, marca = ?, modelo = ?, almacenamiento = ? WHERE id = ?";

            } else if (tipo.equals("Accesorio")) {

                sql = "UPDATE producto SET nombre = ?, precio = ?, stock = ?, marca = ?, tipo_accesorio = ?, compatibilidad = ? WHERE id = ?";

            } else {

                lblMensaje.setText("Tipo de producto incorrecto");
                return;

            }

            try (Connection con = ConeccionBD.getConnection()) {

                PreparedStatement pst = con.prepareStatement(sql);

                pst.setString(1, txtNombre.getText());
                pst.setString(2, txtPrecio.getText());
                pst.setString(3, txtStock.getText());

                if (tipo.equals("Videojuego")) {

                    pst.setString(4, txtClasificacion.getText());
                    pst.setString(5, txtGenero.getText());
                    pst.setString(6, txtPlataforma.getText());

                } else if (tipo.equals("Consola")) {

                    pst.setString(4, txtMarca.getText());
                    pst.setString(5, txtModelo.getText());
                    pst.setString(6, txtAlmacenamiento.getText());

                } else if (tipo.equals("Accesorio")) {

                    pst.setString(4, txtMarca.getText());
                    pst.setString(5, txtTipoAccesorio.getText());
                    pst.setString(6, txtCompatibilidad.getText());

                }

                pst.setString(7, String.valueOf(p.getId()));

                pst.executeUpdate();

                System.out.println("Producto modificado correctamente");

                pantallaInventario(stage);

            } catch (SQLException e) {
                lblMensaje.setText(e.getMessage());
            }
        });

        btnEliminar.setOnAction(event -> {

            Producto p = tabla.getSelectionModel().getSelectedItem();

            if (p == null) {
                lblMensaje.setText("Seleccione un producto");
                return;
            }

            try (Connection con = ConeccionBD.getConnection()) {

                String sql = "DELETE FROM producto WHERE id = ?";

                PreparedStatement pst = con.prepareStatement(sql);

                pst.setString(1, String.valueOf(p.getId()));

                pst.executeUpdate();

                System.out.println("Producto eliminado correctamente");

                pantallaInventario(stage);

            } catch (SQLException e) {
                lblMensaje.setText(e.getMessage());
            }
        });

        Button btnVolver = new Button("Volver");

        btnVolver.setOnAction(event -> {
            MenuPrincipal menu = new MenuPrincipal();
            menu.pantallaMenu(stage);
        });

        VBox boxTabla = new VBox(10,
                titulo,
                tabla,
                btnModificar,
                btnEliminar,
                btnVolver
        );

        VBox boxGeneral = new VBox(5,
                lblId, txtId,
                lblNombre, txtNombre,
                lblPrecio, txtPrecio,
                lblStock, txtStock,
                lblTipo, txtTipo,
                btnNuevo,
                btnGuardar,
                lblMensaje
        );

        VBox boxDetalles = new VBox(5,
                lblClasificacion, txtClasificacion,
                lblGenero, txtGenero,
                lblPlataforma, txtPlataforma,
                lblMarca, txtMarca,
                lblModelo, txtModelo,
                lblAlmacenamiento, txtAlmacenamiento,
                lblTipoAccesorio, txtTipoAccesorio,
                lblCompatibilidad, txtCompatibilidad
        );

        HBox boxPrincipal = new HBox(15,
                boxTabla,
                boxGeneral,
                boxDetalles
        );

        Scene scene = new Scene(boxPrincipal, 1100, 550);

        stage.setTitle("Tienda Friky - Inventario");
        stage.setScene(scene);
        stage.show();
    }
}
