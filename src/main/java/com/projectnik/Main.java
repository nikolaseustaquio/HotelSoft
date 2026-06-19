package com.projectnik;

import com.projectnik.hospedes.HospedeComum;
import com.projectnik.hospedes.HospedeVIP;
import com.projectnik.hospedes.Quarto;

import java.util.Objects;
import java.util.Scanner;

public class Main {

    static void main() throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do hotel -> ");
        String nomeHotel = sc.nextLine();

        Hotel hotel = new Hotel(nomeHotel);

        while(true){


            System.out.print("""
                    ----------------------------------
                    Sistema do Hotel
                    
                    (1) Cadastrar Hospede
                    (2) Listar Hospedes
                    (3) Listar Quartos
                    (4) Encerrar
                    -----------------------------------
                    ->\s""");
            int e = sc.nextInt();
            sc.nextLine();

            switch (e){

                case 1 -> cadastrarHospede(sc, hotel);
                case 2 -> hotel.listarHospedes();
                case 3 -> hotel.listarQuartos();
                case 4 -> encerrarPrograma();
                default -> System.out.println("Erro ao cadastrarHospede!");

            }
        }
    }

    public static void cadastrarHospede(Scanner sc, Hotel hotel) throws InterruptedException {
        Quarto quarto = cadastrarQuarto(sc, hotel);
        hotel.adicionarQuarto(quarto);
        System.out.print("Nome do hospede: ");
        String nome = sc.nextLine();

        System.out.print("Cadastre E-MAIL: ");
        String email = sc.nextLine();
        System.out.print("""
                ----------------------------------
                Escolha o tipo de hospede
                (1) Hospede Comum
                (2) Hospede VIP
                ----------------------------------
                ->\s""");
        int e = sc.nextInt();
        sc.nextLine();
        System.out.println("----------------------------------");
        System.out.println("Deseja fazer a reserva agora? Digite S");
        String s = sc.next();
        System.out.println("----------------------------------");
        if(e == 1){
            HospedeComum hospedeComum = new HospedeComum(nome, email);
            hotel.adicionarHospede(hospedeComum);
            Thread.sleep(800);
            fazerReserva(s);
            if (fazerReserva(s)){
                System.out.print("Quantos dias -> ");
                int dias = sc.nextInt();
                sc.nextLine();
                hospedeComum.reservar(dias, quarto);
            }
            Thread.sleep(800);
            System.out.println("Cadastro realizado com sucesso!");
            Thread.sleep(800);

        }else if (e == 2){

            HospedeVIP hospedeVIP = new HospedeVIP(nome, email);
            hotel.adicionarHospede(hospedeVIP);
            Thread.sleep(800);

            if (fazerReserva(s)){
                System.out.print("Quantos dias -> ");
                int dias = sc.nextInt();
                sc.nextLine();
                hospedeVIP.reservar(dias, quarto);
            }
            Thread.sleep(800);
            System.out.println("Cadastro realizado com sucesso!");
            Thread.sleep(800);

        }else{
            System.out.println("Hospede Invalido! Repita o processo!");

        }
    }

    public static boolean fazerReserva(String s) {
        return Objects.equals(s, "S");
    }


    public static Quarto cadastrarQuarto(Scanner sc, Hotel hotel){
        System.out.println("----------------------------------");
        System.out.print("Número do quarto: ");
        int numeroQuarto = sc.nextInt();
        sc.nextLine();

        System.out.print("Diária do quarto: ");
        double diaria = sc.nextDouble();
        sc.nextLine();
        System.out.println("----------------------------------");

        return new Quarto(numeroQuarto, diaria);
    }

    public static void encerrarPrograma(){
        System.out.println("Programa encerrado!");
        System.exit(0);
    }
}
