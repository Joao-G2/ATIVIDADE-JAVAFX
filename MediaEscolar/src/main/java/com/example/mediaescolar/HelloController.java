package com.example.mediaescolar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private TextField NomeAluno;

    @FXML
    private TextField Nota1;

    @FXML
    private TextField Nota2;

    @FXML
    private TextField Nota3;

    @FXML
    private Label LBLresultado;

    @FXML
    private void calcularMedia(){
    try {

        String nome = NomeAluno.getText();
        double n1 = Double.parseDouble(Nota1.getText());
        double n2 = Double.parseDouble(Nota2.getText());
        double n3 = Double.parseDouble(Nota3.getText());

        double media = (n1 + n2 + n3) / 3;

        String situacao;

        if (media >= 7){
            situacao = "Aprovado";
        } else if (media >= 4 ) {
            situacao = "Recuperação";
        } else {
            situacao = "Reprovado";
        }

        LBLresultado.setText(
                String.format("Aluno: %s - média: %.2f - %s.", nome, media, situacao)
        );
    }
    catch (NumberFormatException e){
        LBLresultado.setText("Erro: digite apenas números nas notas!");
    }


    }




}
