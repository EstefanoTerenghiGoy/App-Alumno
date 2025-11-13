/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.Alumno;

/**
 * FXML Controller class
 *
 * @author Estéfano
 */
public class ViewController implements Initializable {

    @FXML
    private ListView<Alumno> listViewAlumnos;
    
    @FXML
    private Button btnAgregar;
    
    @FXML
    private Button btnModificar;
    
    @FXML
    private Button btnEliminar;
    
    private List<Alumno> listaAlumnos;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.listaAlumnos = new ArrayList<>();
    }    
    
    @FXML
    private void agregar(ActionEvent e){
        this.abrirFormulario(null);
    }
    
    @FXML
    private void modificar(ActionEvent e){
        Alumno seleccionado = this.listViewAlumnos.getSelectionModel().getSelectedItem();
        
        if (seleccionado != null)
        this.abrirFormulario(seleccionado);
    }
    
    @FXML
    private void eliminar(ActionEvent e){
        Alumno seleccionado = this.listViewAlumnos.getSelectionModel().getSelectedItem();
        
        if (seleccionado != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar eliminación");
            alert.setHeaderText("¿Desea eliminar al alumno" + seleccionado.getNombre() + "?");
            alert.setContentText(seleccionado.toString());
            
            Optional<ButtonType> resultado = alert.showAndWait();
            
            if (resultado.isPresent() && resultado.get() == ButtonType.OK){
                this.listaAlumnos.remove(seleccionado);
                this.actualizarListView();
            }
        }
    }
    
    private void abrirFormulario(Alumno alumnoExistente){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/viewFormulario.fxml"));

            Scene scene = new Scene(loader.load());
            
            ViewFormularioController controller = loader.getController();
            
            controller.setAlumno(alumnoExistente);
            
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL); //Indicarle a la stage que inicie una ventana modal
            stage.setScene(scene); 
            stage.showAndWait();
            
            Alumno resultado = controller.getAlumno();
            
            
            if (resultado != null){
                if (alumnoExistente == null){
                    // AGREGAR
                    this.listaAlumnos.add(resultado);
                }
                // Si es modificar, el objeto ya está modificado (no hay que volver a agregarlo)
            }

            this.actualizarListView();
            
        } catch (Exception e) {
        }
    }
    
    private void actualizarListView(){
        this.listViewAlumnos.getItems().clear();
        this.listViewAlumnos.getItems().addAll(this.listaAlumnos);
        
    }
    
}
