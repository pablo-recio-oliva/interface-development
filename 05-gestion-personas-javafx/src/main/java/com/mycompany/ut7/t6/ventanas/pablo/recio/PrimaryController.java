package com.mycompany.ut7.t6.ventanas.pablo.recio;

import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PrimaryController {
    
    @FXML
    private TableColumn nombre;
    @FXML
    private TableColumn apellidos;
    @FXML
    private TableColumn edad;

    private ObservableList<Persona> personas;

    @FXML
    private TextField pedirnombre;
    @FXML
    private TextField pedirapellido;
    @FXML
    private TextField pediredad;

    @FXML
    private TableView tabla;

    public void initialize() {
        personas = FXCollections.observableArrayList();
        this.nombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        this.apellidos.setCellValueFactory(new PropertyValueFactory<>("apellidos"));
        this.edad.setCellValueFactory(new PropertyValueFactory<>("edad"));
    }

    public PrimaryController() {
    }

    @FXML
    private void agregarPersona() throws IOException {
        // Cargar el fxml de nuevapersona
        FXMLLoader loader = new FXMLLoader(getClass().getResource("nuevapersona.fxml"));
        // Cargo la ventana
        Parent root = loader.load();
        // Creo el Scene
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(scene);
        
        // Crear el Controller de nuevaPersona para obtener la persona nueva
        NuevapersonaController nuevaController = loader.getController();

        // Visualizamos la nueva ventana y esperamos (ShowandWait())
        stage.showAndWait();
        
        // Volvemos aqui, por lo que cogemos la persona del controlador
        Persona p = nuevaController.getPersona();
        if (p != null) {
            this.personas.add(p);
            this.tabla.setItems(personas);
        }
        
    }

    @FXML
    private void modificarPersona(ActionEvent event) throws IOException {
        Persona seleccionada = (Persona) tabla.getSelectionModel().getSelectedItem();
        int numero = this.tabla.getSelectionModel().getSelectedIndex();
        // Cargar el fxml de nuevapersona
        FXMLLoader loader = new FXMLLoader(getClass().getResource("modificarpersona.fxml"));
        // Cargo la ventana
        Parent root = loader.load();
        // Creo el Scene
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(scene);
        
        // Coger el Controller de nuevaPersona para obtener la persona nueva
        ModificarpersonaController modificarController = loader.getController();
        modificarController.Inicializar(personas, numero);

        // Visualizamos la nueva ventana y esperamos (ShowandWait())
        stage.showAndWait();
        
        // Volvemos aqui, por lo que cogemos la persona del controlador
        Persona p = modificarController.getPersona();
        if (p != null) {
            this.personas.set(numero, p);
            this.tabla.setItems(personas);
        }
    }

    @FXML
    private void eliminarPersona(ActionEvent event) {
        Persona seleccionada = (Persona) tabla.getSelectionModel().getSelectedItem();
        // que esté seleccionada alguna fila
        if (seleccionada != null) {
            // elimina de la lista, y  al tabla a su vez claro
            this.personas.remove(seleccionada);

            // limpiar los textfield cuando toque el boton
            this.pedirnombre.clear();
            this.pedirapellido.clear();
            this.pediredad.clear();
        } else {
            System.out.println("Por favor, selecciona una persona para poderla eliminar");
        }        
    }
}