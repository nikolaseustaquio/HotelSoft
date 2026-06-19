package com.projectnik;

import com.projectnik.hospedes.Quarto;

import java.util.ArrayList;

public class Hotel {
    private String nome;
    private ArrayList<Hospede> hospedes;
    private ArrayList<Quarto> quartos;

    public Hotel(String nome) {
        this.nome = nome;
        this.hospedes = new ArrayList<>();
        this.quartos = new ArrayList<>();
    }

    public void adicionarHospede(Hospede h){
        System.out.println("----- HOTEL " + nome + " -----");
        hospedes.add(h);
    }

    public void adicionarQuarto(Quarto q){
        quartos.add(q);
    }

    public void listarHospedes(){
        hospedes.forEach(System.out::println);
    }

    public void listarQuartos(){
        quartos.forEach(System.out::println);
    }
}
