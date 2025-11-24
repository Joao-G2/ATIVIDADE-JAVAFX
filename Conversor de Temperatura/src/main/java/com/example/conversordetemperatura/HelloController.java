package com.example.conversordetemperatura;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

@FXML
    private Label LBLResultado;

    @FXML
    private TextField Temperatura;


@FXML
    private void ConverterTemperatura(ActionEvent event){
    try {
        double c = Double.parseDouble(Temperatura.getText());
        double f = (c * 9 / 5) + 32;
        LBLResultado.setText(String.format("%.2f °F", f));
    } catch (NumberFormatException e) {
        LBLResultado.setText("Valor inválido!");
    }
}

    @FXML
    private void ConverterCelsius(ActionEvent event) {
        try {
            double f = Double.parseDouble(Temperatura.getText());
            double c = (f - 32) * 5 / 9;
            LBLResultado.setText(String.format("%.2f °C", c));
        } catch (NumberFormatException e) {
            LBLResultado.setText("Valor inválido!");
        }
    }


}



















