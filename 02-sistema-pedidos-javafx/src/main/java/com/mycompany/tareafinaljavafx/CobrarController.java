/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.tareafinaljavafx;

import java.io.FileWriter;
import java.io.PrintWriter;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class CobrarController {

    @FXML
    private TextArea areaPedido;

    public void inicializar(ObservableList<Pedido> pedidos, double total) {
        StringBuilder texto = new StringBuilder();
        texto.append("=== PEDIDO ===\n\n");
        
        for (Pedido p : pedidos) {
            texto.append("- ").append(p.getHamburguesa())
                 .append(" | Extras: ").append(p.getExtras())
                 .append(" | ").append(p.getPrecio()).append(" €\n");
        }
        
        texto.append("\n================\n");
        texto.append("TOTAL: ").append(String.format("%.2f", total)).append(" €");
        
        areaPedido.setText(texto.toString());
        guardarEnFichero(pedidos, total);
    }

    private void guardarEnFichero(ObservableList<Pedido> pedidos, double total) {
        try {
            PrintWriter out = new PrintWriter(new FileWriter("pedido.txt"));
            out.println("=== PEDIDO ===");
            for (Pedido p : pedidos) {
                out.println(p.getHamburguesa() + " | " + p.getExtras() + " | " + p.getPrecio() + " €");
            }
            out.println("TOTAL: " + total + " €");
            out.close();
        } catch (Exception e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    @FXML
    private void cerrarVentana(ActionEvent event) {
        Node source = (Node) event.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        stage.close();
    }
}
