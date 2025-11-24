package com.example.cadastrosimples;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {

    @FXML
    private TextField TXTNome;

    @FXML
    private TextField TXTidade;

    @FXML
    private ComboBox<String> comboCurso;

    @FXML
    private TableView<Aluno> tabela;

    @FXML
    private TableColumn<Aluno, String> colNome;

    @FXML
    private TableColumn<Aluno, Integer> colIdade;

    @FXML
    private TableColumn<Aluno, String> colCurso;

    private final ObservableList<Aluno> listaAlunos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Preenche combo
        comboCurso.setItems(FXCollections.observableArrayList("ADS", "Direito", "Medicina", "Engenharia"));

        // Liga tabela às propriedades do Aluno
        colNome.setCellValueFactory(c -> c.getValue().nomeProperty());
        colIdade.setCellValueFactory(c -> c.getValue().idadeProperty().asObject());
        colCurso.setCellValueFactory(c -> c.getValue().cursoProperty());

        tabela.setItems(listaAlunos);
    }

    @FXML
    private void adicionarAluno() {
        String nome = TXTNome.getText().trim();
        String idadeTxt = TXTidade.getText().trim();
        String curso = comboCurso.getValue();

        if (nome.isEmpty()) {
            alerta("Aviso", "O nome não pode estar vazio!");
            return;
        }

        int idade;

        // Aqui estava o problema antes!
        try {
            idade = Integer.parseInt(idadeTxt);
        } catch (NumberFormatException e) {
            alerta("Aviso", "Idade inválida!");
            return;
        }

        // Validação opcional
        if (idade < 1 || idade > 120) {
            alerta("Aviso", "A idade deve estar entre 1 e 120!");
            return;
        }

        if (curso == null) {
            alerta("Aviso", "Escolha um curso!");
            return;
        }

        // Adiciona aluno
        Aluno aluno = new Aluno(nome, idade, curso);
        listaAlunos.add(aluno);

        // Limpa campos
        TXTNome.clear();
        TXTidade.clear();
        comboCurso.getSelectionModel().clearSelection();
    }

    @FXML
    private void excluirAluno() {
        Aluno selecionado = tabela.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            listaAlunos.remove(selecionado);
        } else {
            alerta("Aviso", "Selecione um aluno para excluir!");
        }
    }

    private void alerta(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
