package com.danieldev;

import com.danieldev.model.iPhone;

public class Main {

    public static void main(String[] args) {

        iPhone iphone = new iPhone();

        System.out.println("=== MÚSICA ===");
        iphone.selecionarMusica("Joao e Maria - Djonga");
        iphone.tocar();
        iphone.pausar();

        System.out.println("\n=== TELEFONE ===");
        iphone.ligar("11999999999");
        iphone.atender();
        iphone.iniciarCorreioVoz();

        System.out.println("\n=== INTERNET ===");
        iphone.exibirPagina("https://www.google.com");
        iphone.adicionarNovaAba();
        iphone.atualizarPagina();
    }
}