/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.ut7.t6.ventanas.pablo.recio;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author alumno
 */
public class ModificarpersonaController implements Initializable {

    @FXML
    private TextField pedirnombre;
    @FXML
    private TextField pedirapellido;
    @FXML
    private TextField pediredad;
    
    Persona p;
    
    private ObservableList<Persona> personas;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }
    
    public void Inicializar(ObservableList<Persona> personas, int numeroPersona){
        this.personas = personas;
        p = personas.get(numeroPersona);
        this.pedirnombre.setText(p.getNombre());
        this.pedirapellido.setText(p.getApellidos());
        this.pediredad.setText("" + p.getEdad());
    }

    @FXML
    private void modificar(ActionEvent event) {
        String n = this.pedirnombre.getText();
        String a = this.pedirapellido.getText();
        String e = this.pediredad.getText();
        //int edad = Integer.valueOf(edad);
        
        p = new Persona(n, a, e);

        Node source = (Node) event.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        stage.close();
    }
    
    public Persona getPersona(){
        return p;
    }
    
}
