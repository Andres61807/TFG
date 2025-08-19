/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tfg;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.mycompany.tfg.entities.Usuario;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
/*
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
/**
 *
 * @author Andres
 */
public class ControllerLogin {
    @FXML private Pane paneSingUp;
    @FXML private Pane paneLogin;
    @FXML private Pane paneNewPass;
    @FXML private Button btnConfCode;
    @FXML private Button btnSendCode;
    @FXML private Pane panePass;
    @FXML private CheckBox chboxRemeber;
    @FXML private TextField textUser;
    @FXML private Label lblBadCode;
    @FXML private Label lblBadPass;
    @FXML private Label lblPassMatch;
    @FXML private Label lblPassNewUser;
    @FXML private Label lblPassMatch2;
    @FXML private PasswordField textfNewUserPass;
    @FXML private PasswordField textfNewUserConPass;
    @FXML private PasswordField textfPass;
    @FXML private TextField textNewUserMail;
    @FXML private TextField textfNewUser;
    @FXML private Text textBadPass;
    @FXML private Label lblBadMail;
    
    private Conexion con=new Conexion();
    //Conexion con=RetrofitClientInstance.getRetrofitInstance().create(Conexion.class);
    
    
    //Este metodo se ejecuta al cargar los componentes de forma automatica. 
    //El metodo comprueba si el usuario dejo marcado el boton de recordar usuario en su ultima sesion y lo escribe de forma automatica en el campo correspondiente
    @FXML
    private void initialize(){   
        if(Integer.parseInt(com.mycompany.tfg.Properties.getProperty("Recordar"))==1){
            chboxRemeber.setSelected(true);
            textUser.setText(com.mycompany.tfg.Properties.getProperty("Usuario"));
        }
    }
    
    
    //este metodo comprueba si el usuario quiere guardar el usuario o no 
    @FXML
    private void checkRem(){
        if(!chboxRemeber.isSelected()){
            com.mycompany.tfg.Properties.setProperty("Recordar", "0");
        } else{
            com.mycompany.tfg.Properties.setProperty("Recordar", "1");
        }
    }
    
    //Cambiar para que funcione con los datos de la base de datos 
    @FXML
    private void switchToLib() throws IOException{ 
        
        Usuario user=con.logUser(textUser.getText(), textfPass.getText());
        
        if(user!=null){
            App.user=user;
            if(user.getEditorial()==null){
                
                App.setRoot("Biblioteca");
                com.mycompany.tfg.Properties.setProperty("Usuario",textUser.getText());
                Stage stage=App.getPrimaryStage();
                stage.setWidth(1280);
                stage.setHeight(720);
                stage.centerOnScreen();
            } else {
                App.setRoot("Editorial");
                com.mycompany.tfg.Properties.setProperty("Usuario",textUser.getText());
                Stage stage=App.getPrimaryStage();
                stage.setWidth(1320);
                stage.setHeight(720);
                stage.centerOnScreen();    
            }
        } else{ 
            lblBadPass.setVisible(true);
        }
    }
    

    @FXML
    private void switchToForgotPass() throws IOException{
        showForgotPassPanel();
    }
    

    @FXML
    private void switchToNewAccount() throws IOException{
        showSignUpPanel();
    }
    
    @FXML
    private void createUser() throws IOException{
        if(validateNewUser()){
            // con.crearNuevoUsuario(textfNewUser.getText(), textfNewUserPass.getText());
            // encriptaPass(textfNewUserPass.getText());
            // showLoginPanel();
        }
    }
    

    @FXML
    private void sendConfCode(){
        showNewPassPanel();
    }
    
 
    @FXML
    private void sendCode(){
        showBtnConf();
    }
    
  
    @FXML
    private void sendPass(){
        showLoginPanel();
    }
    
    // Muestra el panel de login
    private void showLoginPanel() {
        
        paneLogin.setVisible(true);
        paneLogin.setDisable(false);

        paneSingUp.setVisible(false);
        paneSingUp.setDisable(true);

        panePass.setVisible(false);
        panePass.setDisable(true);
        lblBadPass.setVisible(false);
    }

    // Muestra el panel de nuevo usuario
    private void showSignUpPanel() {
        paneSingUp.setVisible(true);
        paneSingUp.setDisable(false);

        paneLogin.setVisible(false);
        paneLogin.setDisable(true);

        panePass.setVisible(false);
        panePass.setDisable(true);
        textBadPass.setVisible(false);
        lblBadMail.setVisible(false);
        lblPassMatch2.setVisible(false);
    }

// Muestra el panel de recuperación de contraseña
    private void showForgotPassPanel() {
        panePass.setVisible(true);
        panePass.setDisable(false);

        paneLogin.setVisible(false);
        paneLogin.setDisable(true);

        paneSingUp.setVisible(false);
        paneSingUp.setDisable(true);

        // Resetear subpaneles
        paneNewPass.setVisible(false);
        btnConfCode.setVisible(false);
        btnSendCode.setVisible(true);
    }
    
    // cambia la visibilidad del boton de codigo
    private void showBtnConf() {
        btnSendCode.setVisible(false);
        btnConfCode.setVisible(true);
    }

    // Muestra el panel para nueva contraseña
    private void showNewPassPanel() {
        paneNewPass.setVisible(true);
    }
    
    //Comprueba si los datos proporcionados por el usuario son validos antes de mandarlos a la db
    private Boolean validateNewUser(){
        boolean pass=false;
        boolean mail=false;
        //Comprueba si las contraseñas coinciden
        if(matchPass(textfNewUserConPass.getText(),textfNewUserPass.getText())){
            //comprueba si la contraseña esta bien formateada
            if(!validPass(textfNewUserPass.getText())){
                textfNewUserPass.setText("");
            } else{
                textBadPass.setVisible(false);
                pass=true;
            }
            lblPassMatch2.setVisible(false);
        } else{
            textfNewUserPass.setText("");
            textfNewUserConPass.setText("");
            lblPassMatch2.setVisible(true); 
            textBadPass.setVisible(true);
        }
        //comprueba si el correo esta bien formateado
        if(!validEmail(textNewUserMail.getText())){
            textNewUserMail.setText("");           
            lblBadMail.setVisible(true);
        } else{
            lblBadMail.setVisible(false);
            mail=true;
        }
        if(mail&&pass){
            return true;
        } else{
            return false;
        }
    }
    
    //valida el correo
    private Boolean validEmail(String email){
        Pattern pattern=Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
        Matcher matcher=pattern.matcher(email); 
        return matcher.matches();
    }
    //valida la contraseña
    private Boolean validPass(String pass){
        Pattern pattern=Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{12,}$");       
        Matcher matcher=pattern.matcher(pass); 
        return matcher.matches();
    }
    //valida que la ambas contraseñas coincidan 
    private Boolean matchPass(String pass1, String pass2){
        if(pass1.equals(pass2)){
            return true;
        } else{
            return false;
        }
    }
    
    //llama a los metodos correspondientes para encriptar la contraseña
    private void encriptaPass(String password){
        String semilla=ManejaArchivos.creaSemilla();
        String encriptaPass = ManejaArchivos.encriptaPass(password, semilla);
        //aqui se deberia mandar tanto la semilla como la contraseña a traves de la api para que se guarden 
    }
}
