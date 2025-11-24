package com.example.luz;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ContaController {

    @FXML
    private TextField inputNome;

    @FXML
    private TextField inputConsumo;

    @FXML
    private ComboBox<String> comboTipo;

    @FXML
    private Label resultado;

    @FXML
    public void initialize() {
        comboTipo.getItems().addAll("Residencial", "Comercial", "Industrial");
    }

    @FXML
    private void calcular() {
        String nome = inputNome.getText();
        String tipo = comboTipo.getValue();
        String consumoStr = inputConsumo.getText();

        if (nome.isEmpty() || tipo == null || consumoStr.isEmpty()) {
            resultado.setText("Preencha todos os campos.");
            return;
        }

        double consumo;
        try {
            consumo = Double.parseDouble(consumoStr);
        } catch (NumberFormatException e) {
            resultado.setText("Consumo inválido.");
            return;
        }

        double valor = switch (tipo) {
            case "Residencial" -> consumo * 0.60;
            case "Comercial"   -> consumo * 0.48;
            case "Industrial"  -> consumo * 0.75;
            default -> 0.0;
        };

        resultado.setText(
                String.format(
                        "Cliente: %s — Tipo: %s — Consumo: %.0f kWh — Valor: R$ %.2f",
                        nome, tipo, consumo, valor
                )
        );
    }
}
