package com.cts.model;

public class Usuario {
    private int id;
    private String nome;
    private String email;
    private int idade;

    // Constructor, getters, and setters
    public Usuario(int id, String nome, String email, int idade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public int getIdade() { return idade; }
}
