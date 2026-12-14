package com.mycompany.questao07;

public class ContaCorrente extends Conta {
    private double limiteCredito;

    public ContaCorrente(int numero, String titular, double limiteCredito){
        super(numero, titular);

        if(limiteCredito < 0 || Double.isNaN(limiteCredito) || Double.isInfinite(limiteCredito)){
            throw new IllegalArgumentException("O limite de crédito deve ser válido e não negativo");
        }

        this.limiteCredito = limiteCredito;
    }

    @Override
    public boolean sacar(double valor){
        return debitar(valor, limiteCredito);
    }

    @Override
    public String getTipoConta(){
        return "Conta corrente";
    }
}
