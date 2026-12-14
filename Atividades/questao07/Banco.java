package com.mycompany.questao07;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<Conta> contas = new ArrayList<>();

    public void adicionarConta(Conta conta){
        if(conta != null){
            contas.add(conta);
        }
    }

    public Conta buscarConta(int numero){
        for(Conta conta: contas){
            if(conta.getNumero() == numero){
                return conta;
            }
        }

        return null;
    }

    public void listarContas(){
        for(Conta conta: contas){
            conta.exibirDados();
        }
    }
}
