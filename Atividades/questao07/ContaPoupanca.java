package com.mycompany.questao07;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(int numero, String titular){
        super(numero, titular);
    }

    @Override
    public boolean sacar(double valor){
        return debitar(valor, 0.0);
    }

    public boolean aplicarRendimento(double taxa){
        if(!valorValido(taxa) || consultarSaldo() <= 0){
            return false;
        }

        double rendimento = consultarSaldo() * taxa;
        return depositar(rendimento);
    }

    @Override
    public String getTipoConta(){
        return "Conta poupança";
    }
}
