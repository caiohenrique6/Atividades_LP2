package com.mycompany.questao08;

public class Telegram implements CanalComunicacao {
    private String usuario;

    public Telegram(String usuario){
        this.usuario = usuario;
    }

    @Override
    public void enviar(String mensagem){
        System.out.println("Telegram enviado para " + usuario + ": " + mensagem);
    }
}
