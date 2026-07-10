package com.mycompany.tareafinaljavafx;

import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PrimaryController {

    @FXML
    private TableView<Pedido> tabla;
    @FXML
    private TableColumn colHamburguesa;
    @FXML
    private TableColumn colPan;
    @FXML
    private TableColumn colExtras;
    @FXML
    private TableColumn colPrecio;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnCobrar;
    @FXML
    private ToggleGroup grupoPan;
    @FXML
    private ComboBox<String> comboHamburguesa;
    @FXML
    private RadioButton rbtnIntegral;
    @FXML
    private RadioButton rbtnNormal;
    @FXML
    private RadioButton rbtnMollete;
    @FXML
    private CheckBox checkQueso;
    @FXML
    private CheckBox checkBacon;
    @FXML
    private CheckBox checkHuevo;
    @FXML
    private ImageView imgHamburguesas;

    private ObservableList<Pedido> listaPedidos;

    public void initialize() {
        listaPedidos = FXCollections.observableArrayList();
        this.colHamburguesa.setCellValueFactory(new PropertyValueFactory<>("hamburguesa"));
        this.colPan.setCellValueFactory(new PropertyValueFactory<>("pan"));
        this.colExtras.setCellValueFactory(new PropertyValueFactory<>("extras"));
        this.colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        tabla.setItems(listaPedidos);

        comboHamburguesa.getItems().add("Hamburguesa Clásica");
        comboHamburguesa.getItems().add("Hamburguesa de Pollo");
        comboHamburguesa.getItems().add("Hamburguesa XXL");

        comboHamburguesa.setValue("Hamburguesa Clásica");

        comboHamburguesa.setOnAction(e -> cambiarImagen());

        cambiarImagen();
    }

    @FXML
    private void anadirPedido(ActionEvent event) {
        String hamburguesa = (String) comboHamburguesa.getValue();

        String pan = "";
        if (rbtnNormal.isSelected()) {
            pan = "Normal";
        } else if (rbtnIntegral.isSelected()) {
            pan = "Integral";
        } else if (rbtnMollete.isSelected()) {
            pan = "Mollete";
        }

        String extras = "";
        if (checkQueso.isSelected()) {
            extras += "Queso ";
        }
        if (checkBacon.isSelected()) {
            extras += "Bacon ";
        }
        if (checkHuevo.isSelected()) {
            extras += "Huevo ";
        }

        String precio = calcularPrecio(hamburguesa, checkQueso, checkBacon, checkHuevo);

        Pedido p = new Pedido(hamburguesa, pan, extras, precio);
        listaPedidos.add(p);
    }

    @FXML
    private void eliminarPedido(ActionEvent event) {
        Pedido seleccionado = tabla.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            System.out.println("Selecciona un pedido primero");
            return;
        }

        listaPedidos.remove(seleccionado);
    }

    @FXML
    private void cobrarPedido(ActionEvent event) throws IOException {
        if (listaPedidos.isEmpty()) {
            System.out.println("No hay pedidos para cobrar");
            return;
        }

        double total = 0;
        for (Pedido p : listaPedidos) {
            total += Double.parseDouble(p.getPrecio());
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("cobrar.fxml"));
        Parent root = loader.load();

        CobrarController controller = loader.getController();
        controller.inicializar(listaPedidos, total);

        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(new Scene(root));
        stage.setTitle("Cobrar Pedido");
        stage.showAndWait();

        listaPedidos.clear();
    }

    @FXML
    private void seleccionarFila(MouseEvent event) {
    }

    @FXML
    private void cambiarImagen() {
        String seleccion = comboHamburguesa.getValue();
        if (seleccion == null) {
            return;
        }
        String urlImagen = "";

        if (seleccion.equals("Hamburguesa Clásica")) {
            urlImagen = "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=300";
        } else if (seleccion.equals("Hamburguesa de Pollo")) {
            urlImagen = "https://images.unsplash.com/photo-1529042410759-befb1204b468?w=300";
        } else if (seleccion.equals("Hamburguesa XXL")) {
            urlImagen = "https://images.unsplash.com/photo-1594221708779-948adc6844f2?w=300";
        }

        if (!urlImagen.isEmpty()) {
            try {
                Image imagen = new Image(urlImagen, 150, 150, true, true);
                imgHamburguesas.setImage(imagen);
            } catch (Exception e) {
                System.out.println("Error cargando imagen desde: " + urlImagen);
                e.printStackTrace();
            }
        }
    }

    private String calcularPrecio(String hamburguesa, CheckBox checkQueso, CheckBox checkBacon, CheckBox checkHuevo) {
        double precio = 0;
        if (hamburguesa.equalsIgnoreCase("Hamburguesa Clásica")) {
            precio += 5;
        } else if (hamburguesa.equalsIgnoreCase("Hamburguesa de Pollo")) {
            precio += 6;
        } else if (hamburguesa.equalsIgnoreCase("Hamburguesa XXL")) {
            precio += 7;
        }

        if (checkQueso.isSelected()) {
            precio += 1;
        }
        if (checkBacon.isSelected()) {
            precio += 1.5;
        }
        if (checkHuevo.isSelected()) {
            precio += 2;
        }

        String total = String.valueOf(precio);

        return total;
    }

}
