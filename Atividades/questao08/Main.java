package com.mycompany.questao08;

public class Main {

    public static void main(String[] args){
        ServicoNotificacoes servico = new ServicoNotificacoes();

        servico.adicionarCanal(new Email("ana@email.com"));
        servico.adicionarCanal(new SMS("11999990000"));
        servico.adicionarCanal(new WhatsApp("11999990000"));

        servico.enviarParaTodos("Sua conta foi atualizada");

        servico.adicionarCanal(new Telegram("@ana"));
        System.out.println("\nDepois de adicionar o Telegram:");
        servico.enviarParaTodos("Nova notificação");
    }
}
