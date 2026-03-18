package com.danieldev.model;

import com.danieldev.interfaces.AparelhoTelefonico;
import com.danieldev.interfaces.NavegadorInternet;
import com.danieldev.interfaces.ReprodutorMusical;

public class iPhone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {

    private String musicaAtual;
    private String paginaAtual;
    private boolean emLigacao;

    @Override
    public void tocar() {
        if (musicaAtual != null) {
            System.out.println("Tocando: " + musicaAtual);
        } else {
            System.out.println("Nenhuma música selecionada.");
        }
    }

    @Override
    public void pausar() {
        System.out.println("Música pausada.");
    }

    @Override
    public void selecionarMusica(String musica) {
        this.musicaAtual = musica;
        System.out.println("Música selecionada: " + musica);
    }

    @Override
    public void ligar(String numero) {
        emLigacao = true;
        System.out.println("Ligando para: " + numero);
    }

    @Override
    public void atender() {
        emLigacao = true;
        System.out.println("Chamada atendida.");
    }

    @Override
    public void iniciarCorreioVoz() {
        System.out.println("Correio de voz iniciado.");
    }

    @Override
    public void exibirPagina(String url) {
        this.paginaAtual = url;
        System.out.println("Acessando: " + url);
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("Nova aba aberta.");
    }

    @Override
    public void atualizarPagina() {
        if (paginaAtual != null) {
            System.out.println("Atualizando: " + paginaAtual);
        } else {
            System.out.println("Nenhuma página aberta.");
        }
    }
}