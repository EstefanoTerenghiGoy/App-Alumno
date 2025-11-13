/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.Alumno;

/**
 * FXML Controller class
 *
 * @author Estéfano
 */
public class ViewFormularioController implements Initializable {

    @FXML
    private Button btnAceptar;
    
    @FXML
    private Button btnCancelar;
    
    @FXML
    private TextField txtNombre;
    
    @FXML
    private TextField txtApellido;
    
    @FXML
    private TextField txtLegajo;

    private Alumno alumno;
    private boolean confirmado;
    
    public Alumno getAlumno(){
        return this.confirmado ? this.alumno : null;
    }
    
    public void setAlumno(Alumno alumno){
        this.alumno = alumno;
        
        if (alumno != null){
            this.txtLegajo.setText(String.valueOf(alumno.getLegajo()));
            this.txtLegajo.setDisable(true);
            this.txtNombre.setText(alumno.getNombre());
            this.txtApellido.setText(alumno.getApellido());
        }
    }
    
    @FXML
    private void aceptar(ActionEvent e){
        
        String nombre = this.txtNombre.getText();
        String apellido = this.txtApellido.getText();
        String legajo = this.txtLegajo.getText();


        if (this.alumno == null){
            this.alumno = new Alumno(nombre, apellido, Integer.parseInt(legajo));
        } else {
            this.alumno.setNombre(nombre);
            this.alumno.setApellido(apellido);
            this.alumno.setLegajo(Integer.parseInt(legajo));
        }
                
        
        this.confirmado = true;
        this.cerrarVentana();
    }
    
    @FXML
    private void cancelar(ActionEvent e){
        this.cerrarVentana();
    }
    
    private void cerrarVentana(){
        Stage stage = (Stage) this.btnCancelar.getScene().getWindow();
        stage.close();
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
