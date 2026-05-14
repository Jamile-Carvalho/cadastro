package com.example.cadastro.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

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
    public void entrar(){
        String email = txtEmail.getText();
        String senha = txtSenha.getText();
        System.out.println(email);
        System.out.println(senha);
    }
}
