package com.example.montagemdelanche;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LancheController {

    @FXML private TextField txtNome;
    @FXML private ComboBox<String> comboPao;

    @FXML private ToggleGroup grupoCarne;
    @FXML private RadioButton rbBovina;
    @FXML private RadioButton rbFrango;
    @FXML private RadioButton rbSoja;

    @FXML private CheckBox ckQueijo;
    @FXML private CheckBox ckBacon;
    @FXML private CheckBox ckSalada;
    @FXML private CheckBox ckMolho;

    @FXML private Label lblResultado;

    @FXML
    public void initialize() {
        comboPao.getItems().addAll("Francês", "Integral", "Australiano");
    }

    @FXML
    private void gerarPedido() {

        String nome = txtNome.getText();

        if (nome.isEmpty()) {
            lblResultado.setText("Digite o nome do cliente!");
            return;
        }

        String pao = comboPao.getValue();
        if (pao == null) {
            lblResultado.setText("Escolha um tipo de pão!");
            return;
        }

        RadioButton selecionado = (RadioButton) grupoCarne.getSelectedToggle();
        if (selecionado == null) {
            lblResultado.setText("Escolha um tipo de carne!");
            return;
        }

        String carne = selecionado.getText();


        StringBuilder adicionais = new StringBuilder();

        if (ckQueijo.isSelected()) adicionais.append("queijo, ");
        if (ckBacon.isSelected()) adicionais.append("bacon, ");
        if (ckSalada.isSelected()) adicionais.append("salada, ");
        if (ckMolho.isSelected()) adicionais.append("molho, ");

        String adicionaisTexto = adicionais.toString();

        if (!adicionaisTexto.isEmpty()) {
            adicionaisTexto = "com " + adicionaisTexto.substring(0, adicionaisTexto.length() - 2);
        } else {
            adicionaisTexto = "sem adicionais";
        }

        lblResultado.setText("Pedido de " + nome + ": pão " + pao +
                " com carne " + carne + ", " + adicionaisTexto + ".");
    }
}
