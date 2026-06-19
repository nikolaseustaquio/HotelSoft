package com.projectnik;

import java.util.UUID;

public abstract class Hospede {
    private final String id = UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    private String nome;
    private String email;

    public Hospede (String nome, String email){
        this.nome = nome;
        this.email = email;
    }
    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("""
                --------------------
                ID: %s
                Nome: %s
                E-mail: %s
                Tipo: %s
                --------------------
                """, id, nome, email, getTipo());
    }
}
