/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoxfml;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import javafx.fxml.FXML;

/**
 *
 * @author Sala Sistemas
 */
public class ControladorAsignaturas {

    private Logica logica = new Logica();

    @FXML
    private TextField txfCodigo;
    @FXML
    private TextField txfNombre;
    @FXML
    private TextField txfCreditos;
    @FXML
    private TextField txfIntensidad;

    @FXML
    public void guardar() {
        try {
            Asignatura asignatura = new Asignatura(
                    txfCodigo.getText(),
                    txfNombre.getText(),
                    Byte.parseByte(txfCreditos.getText()),
                    Byte.parseByte(txfIntensidad.getText())
            );
            this.logica.ManejadorEventosGuardarAsignatura(asignatura);

            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Gestionar Asignaturas");
            alert.setHeaderText("Asignatura Guardada");
            alert.showAndWait();

        } catch (NumberFormatException e) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Gestionar Asignaturas");
            alert.setHeaderText("Asignatura No Guardada");
            alert.setContentText("Los creditos y la intensidad deben ser Especificados");
            alert.showAndWait();

        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Gestionar Asignaturas");
            alert.setHeaderText("Asignatura No Guardada");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    public void cancelar() {
        txfCodigo.setText("");
        txfNombre.setText("");
        txfCreditos.setText("");
        txfIntensidad.setText("");

    }

    @FXML
    public void buscar() {
        try {
            Asignatura a = logica.ManejadorEventosBuscarAsignatura(txfCodigo.getText());

            txfCodigo.setText(a.getCodigo());
            txfNombre.setText("" + a.getNombre());
            txfCreditos.setText("" + a.getCreditos());
            txfIntensidad.setText("" + a.getIntensidad());
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("Asignatura no encontrada");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
}
