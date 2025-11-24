package com.example.calculadorasimples;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import javax.swing.*;

public class HelloController {

    @FXML
    private Label LBLResultado;

    @FXML
    private TextField Valor1;

    @FXML
    private TextField  Valor2;



    @FXML
    private  void SomaValores(ActionEvent event){
        try {
            double n1 = Double.parseDouble(Valor1.getText());
            double n2 = Double.parseDouble(Valor2.getText());
            double resultado = n1 + n2;

            LBLResultado.setText("Resultado: " + resultado);

        } catch (NumberFormatException e) {
            LBLResultado.setText("Digite valores válidos!");
        }
    }


    @FXML
    private void SubtrairValores() {
        try {
            double n1 = Double.parseDouble(Valor1.getText());
            double n2 = Double.parseDouble(Valor2.getText());
            LBLResultado.setText("Resultado: " + (n1 - n2));
        } catch (Exception e) {
            LBLResultado.setText("Digite valores válidos!");
        }
    }

    @FXML
    private void MultiplicarValores() {
        try {
            double n1 = Double.parseDouble(Valor1.getText());
            double n2 = Double.parseDouble(Valor2.getText());
            LBLResultado.setText("Resultado: " + (n1 * n2));
        } catch (Exception e) {
            LBLResultado.setText("Digite valores válidos!");
        }
    }


    @FXML
    private void DividirValores() {
        try {
            double n1 = Double.parseDouble(Valor1.getText());
            double n2 = Double.parseDouble(Valor2.getText());

            if (n2 == 0) {
                LBLResultado.setText("Erro: divisão por zero!");
                return;
            }

            LBLResultado.setText("Resultado: " + (n1 / n2));
        } catch (Exception e) {
            LBLResultado.setText("Digite valores válidos!");
        }
    }






}









