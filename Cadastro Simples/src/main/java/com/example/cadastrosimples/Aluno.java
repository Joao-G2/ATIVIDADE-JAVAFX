package com.example.cadastrosimples;

import javafx.beans.property.*;

public class Aluno {

    private final StringProperty nome = new SimpleStringProperty();
    private final IntegerProperty idade = new SimpleIntegerProperty();
    private final StringProperty curso = new SimpleStringProperty();

    public Aluno(String nome, int idade, String curso) {
        this.nome.set(nome);
        this.idade.set(idade);
        this.curso.set(curso);
    }

    public String getNome() { return nome.get(); }
    public int getIdade() { return idade.get(); }
    public String getCurso() { return curso.get(); }

    public StringProperty nomeProperty() { return nome; }
    public IntegerProperty idadeProperty() { return idade; }
    public StringProperty cursoProperty() { return curso; }
}
