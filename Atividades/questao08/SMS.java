package com.mycompany.questao08;

public class SMS implements CanalComunicacao {
    private String telefone;

    public SMS(String telefone){
        this.telefone = telefone;
    }

    @Override
    public void enviar(String mensagem){
        System.out.println("SMS enviado para " + telefone + ": " + mensagem);
    }
}
