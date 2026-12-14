package com.mycompany.questao08;

public class Email implements CanalComunicacao {
    private String endereco;

    public Email(String endereco){
        this.endereco = endereco;
    }

    @Override
    public void enviar(String mensagem){
        System.out.println("E-mail enviado para " + endereco + ": " + mensagem);
    }
}
