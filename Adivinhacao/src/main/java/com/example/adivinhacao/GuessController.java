package com.example.adivinhacao;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Random;

public class GuessController {

    @FXML
    private TextField inputNumero;

    @FXML
    private Label resultado;

    private int numeroSorteado;

    @FXML
    public void initialize() {
        gerarNovoNumero();
    }

    private void gerarNovoNumero() {
        numeroSorteado = new Random().nextInt(10) + 1;
        resultado.setText("");
        inputNumero.clear();
    }

    @FXML
    private void verificar() {
        try {
            int valorDigitado = Integer.parseInt(inputNumero.getText());

            if (valorDigitado < 1 || valorDigitado > 10) {
                resultado.setText("Digite um número de 1 a 10.");
                return;
            }

            if (valorDigitado == numeroSorteado) {
                resultado.setText("Acertou!");
            } else {
                resultado.setText("Errou! O número era " + numeroSorteado);
            }

        } catch (NumberFormatException e) {
            resultado.setText("Digite um número válido.");
        }
    }

    @FXML
    private void tentarNovamente() {
        gerarNovoNumero();
    }
}
