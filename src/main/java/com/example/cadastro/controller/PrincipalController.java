package com.example.cadastro.controller;

import com.example.cadastro.Contato;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class PrincipalController {
    @FXML
    private Button btnLimpar;

    @FXML
    private Button btnSalvar;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtNome;

    @FXML
    private PasswordField txtSenha;

    @FXML
    private TextField txtTelefone;

    @FXML
    private Label lblDadosPessoais;


    public void receberDados(Contato contato){
        lblDadosPessoais.setText("Seja Bem-Vindo(a)" +contato.getNome());

    }

}
