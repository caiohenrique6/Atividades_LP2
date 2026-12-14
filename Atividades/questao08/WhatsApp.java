package com.mycompany.questao08;

public class WhatsApp implements CanalComunicacao {
    private String telefone;

    public WhatsApp(String telefone){
        this.telefone = telefone;
    }

    @Override
    public void enviar(String mensagem){
        System.out.println("WhatsApp enviado para " + telefone + ": " + mensagem);
    }
}
