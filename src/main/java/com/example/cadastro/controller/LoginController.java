package com.example.cadastro.controller;

import com.example.cadastro.Contato;
import com.example.cadastro.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class LoginController {

    @FXML
    private Button txtBtnEntrar;

    @FXML
    private Button txtBtnLimpar;

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtSenha;

    @FXML
    public void entrar(ActionEvent event) throws IOException {
            List<Contato> contatos = init();
        String email = txtEmail.getText();
        String senha = txtSenha.getText();
        Contato contatoEncontrado = contatos.stream().filter(c->c.getEmail().equals(email)
                && c.getSenha().equals(senha)).findFirst().orElse(null);
        if(Objects.nonNull(contatoEncontrado)){
            //Carregando a próxima tela
            FXMLLoader loader = new FXMLLoader(getClass().
                    getResource("/com/example/cadastro/principal-view.fxml"));

            //conecta e vai para próximas páginas
            Parent root = loader.load();

            PrincipalController principalController = loader.getController();

            principalController.receberDados(contatoEncontrado);

            Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();
        } else{
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Login");
            alert.setContentText("Email ou Senha inválido!");
            alert.setHeaderText("Mensagem");
            alert.showAndWait();
        }
    }

    public List<Contato> init(){
        return List.of(
                new Contato("José","jose@gmail.com","99999999999","123"),
                new Contato("Maria","maria@gmail.com","8888888888","253")
        );
    }

    public void limpar(ActionEvent event){

    }
}
