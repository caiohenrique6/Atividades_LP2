package com.mycompany.questao07;

import java.time.YearMonth;

public class ContaSalario extends Conta {
    private int saquesNoMes;
    private YearMonth mesAtual;

    public ContaSalario(int numero, String titular){
        super(numero, titular);
        this.saquesNoMes = 0;
        this.mesAtual = YearMonth.now();
    }

    @Override
    public boolean sacar(double valor){
        atualizarMes();

        if(!valorValido(valor) || saquesNoMes >= 5){
            return false;
        }

        if(debitar(valor, 0.0)){
            saquesNoMes++;
            return true;
        }

        return false;
    }

    private void atualizarMes(){
        YearMonth mesCorrente = YearMonth.now();

        if(!mesCorrente.equals(mesAtual)){
            this.mesAtual = mesCorrente;
            this.saquesNoMes = 0;
        }
    }

    @Override
    public String getTipoConta(){
        return "Conta salário";
    }
}
