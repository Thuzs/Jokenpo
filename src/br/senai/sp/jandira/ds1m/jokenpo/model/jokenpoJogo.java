package br.senai.sp.jandira.ds1m.jokenpo.model;

import java.util.Scanner;
import java.util.Random;

public class jokenpoJogo {
    String usuario;
    String escolhaComputador;
    int escolhaUsuario;
    String resultado;
    String jogarDeNovo;

    public void obterDados(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("--------------------------");
        System.out.println("*** Vamos jogar Jokenpô! ***");
        System.out.println("--------------------------");
        System.out.println("Escolha uma opção:");

        System.out.println("(1) Pedra");
        System.out.println("(2) Papel");
        System.out.println("(3) Tesoura");
        System.out.println("--------------------------");
        System.out.print("Digite sua escolha: ");
        escolhaUsuario = leitor.nextInt();
        System.out.println("");

    computadorEscolha();
    escolhaUsu();

    }

    public void computadorEscolha(){
        Random gerador = new Random();
        String[] escolhas = {"Pedra", "Papel", "Tesoura"};

        int indice = gerador.nextInt(escolhas.length);
        escolhaComputador = escolhas[indice];

    }
    public void escolhaUsu() {
        if (escolhaUsuario == 1) {
            usuario = "Pedra";
        } else if (escolhaUsuario == 2){
            usuario = "Papel";
        } else if (escolhaUsuario == 3){
            usuario = "Tesoura";
        } else {
            System.out.println("Opção inválida");
        }
        jokenpo();
        exibirResultado();

    }

    public void jokenpo(){
        if (usuario == ("Pedra") && escolhaComputador == "Tesoura"){
           resultado = ("* * *  V O C Ê  V E N C E U ! ! !  * * *");
        } else if (usuario == ("Tesoura") && escolhaComputador == ("Papel")){
            resultado = ("* * *  V O C Ê  V E N C E U ! ! !  * * *");
        } else if (usuario == ("Papel") && escolhaComputador == ("Pedra")){
            resultado = ("* * *  V O C Ê  V E N C E U ! ! !  * * *");
        } else if (usuario == escolhaComputador){
           resultado = ("* * *  E M P A T E ! ! !  * * *");
        } else {
            resultado = ("* * *  V O C Ê  P E R D E U ! ! !  * * *");
        }

    }
    public void jogarNovamente() {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Jogar Novamente (S/N)? ");
        jogarDeNovo = leitor.nextLine();

        if (jogarDeNovo.equals ("S"))  {
            obterDados();
        } else {
            System.out.println("--------------------------");
            System.out.println("* * * F I M * * *");
            System.out.println("--------------------------");
        }
    }
    public void exibirResultado(){
        System.out.println("Você escolheu: "+ usuario);
        System.out.println("O Computador escolheu: "+ escolhaComputador);
        System.out.println("");
        System.out.println(resultado);
        System.out.println("");
        jogarNovamente();

    }
}
