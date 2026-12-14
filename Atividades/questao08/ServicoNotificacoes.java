package com.mycompany.questao08;

import java.util.ArrayList;
import java.util.List;

public class ServicoNotificacoes {
    private List<CanalComunicacao> canais = new ArrayList<>();

    public void adicionarCanal(CanalComunicacao canal){
        if(canal != null){
            canais.add(canal);
        }
    }

    public void enviarNotificacao(CanalComunicacao canal, String mensagem){
        if(canal != null){
            canal.enviar(mensagem);
        }
    }

    public void enviarParaTodos(String mensagem){
        for(CanalComunicacao canal: canais){
            enviarNotificacao(canal, mensagem);
        }
    }
}
