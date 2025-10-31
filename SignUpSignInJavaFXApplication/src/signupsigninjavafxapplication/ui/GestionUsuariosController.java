/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package signupsigninjavafxapplication.ui;

import java.util.logging.Logger;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javax.ws.rs.ForbiddenException;
import javax.ws.rs.InternalServerErrorException;
import signupsigninjavafxapplication.logic.CustomerRESTClient;
import signupsigninjavafxapplication.model.Customer;

/**
 * Controller class for User Management window.
 * @author Javier Martín Uría
 */
public class GestionUsuariosController {
    @FXML
    private TextField tfLogin;
    @FXML
    private TextField tfNombre;
    @FXML
    private Button btCrear;
    @FXML
    private Button btModificar;
    private static final Logger LOGGER=Logger.getLogger("signupsigninjavafxapplication.ui");
    /**
     * 
     * @param stage
     * @param root 
     */
    public void init(Stage stage,Parent root) {
        LOGGER.info("Initializing window.");
        Scene scene = new Scene(root);
        stage.setScene(scene);
        //Establecer el título de la ventana
        stage.setTitle("User management");
        //La ventana no debe ser redimensionable
        stage.setResizable(false);
        //Los botones Crear, Modificar y Eliminar se
        //deshabilitan.
        //btCrear.setDisable(true);
        btModificar.setDisable(true);
        //Los campos Login y Nombre están
        //habilitados.

        //La combo Perfil se carga con las
        //descripciones de los diferentes perfiles de
        //usuario.

        //La combo Departamento se carga con los
        //nombres de los diferentes departamentos.

        //El botón Salir estará habilitado.

        //Se enfoca el campo login
        
        //Asociar manejadores a eventos
        btCrear.setOnAction(this::handleBtCrearOnAction);
        //Asociación de manejadores a properties 
        tfLogin.textProperty().addListener(this::handleTfLoginTextChange);
        tfLogin.focusedProperty().addListener(this::handleTfLoginFocusChange);
        
        
        
        //Mostrar la ventana
        stage.show();


    }
    /**
     * 
     * @param observable
     * @param oldValue
     * @param newValue 
     */
    private void handleTfLoginTextChange(ObservableValue observable,
                                            String oldValue,
                                            String newValue){
    }
    /**
     * 
     * @param observable
     * @param oldValue
     * @param newValue 
     */
    private void handleTfLoginFocusChange(ObservableValue observable,
                                            Boolean oldValue,
                                            Boolean newValue){
        if(!newValue){
            
        }
    }
    /**
     * 
     * @param event 
     */
    private void handleBtCrearOnAction(ActionEvent event){
        CustomerRESTClient client=null;
        try{
            //Validar datos de ventana
            
            //Crear un objeto Customer
            Customer customer=new Customer();
            //Establecer propiedades del objeto a partir de los 
            //valores de los campos
            customer.setEmail(tfNombre.getText().trim());
            client=new CustomerRESTClient();
            client.create_XML(customer);
            //Indicar al usuario que se ha registrado
            new Alert(AlertType.INFORMATION,"User data succesfully registered!!!").showAndWait();
            //abrir ventana de Sign in
        }catch(InternalServerErrorException e){
            LOGGER.warning(e.getLocalizedMessage());
            new Alert(AlertType.INFORMATION,"Unexpected Server error:\ntry later!!!").showAndWait();
        }catch(ForbiddenException e){
            LOGGER.warning(e.getLocalizedMessage());
            new Alert(AlertType.INFORMATION,"Email already exists!!!").showAndWait();
        }catch(Exception e){
            LOGGER.warning(e.getLocalizedMessage());
            new Alert(AlertType.INFORMATION,e.getLocalizedMessage()).showAndWait();
        }finally{
            client.close();
        }            
    }
    
}
