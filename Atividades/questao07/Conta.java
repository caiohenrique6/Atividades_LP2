package com.mycompany.questao07;

public abstract class Conta {
    private int numero;
    private String titular;
    private double saldo;

    public Conta(int numero, String titular){
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0.0;
    }

    public boolean depositar(double valor){
        if(!valorValido(valor)){
            return false;
        }

        this.saldo = this.saldo + valor;
        return true;
    }

    public abstract boolean sacar(double valor);

    protected boolean debitar(double valor, double limite){
        if(!valorValido(valor) || valor > this.saldo + limite){
            return false;
        }

        this.saldo = this.saldo - valor;
        return true;
    }

    protected boolean valorValido(double valor){
        return valor > 0 && !Double.isNaN(valor) && !Double.isInfinite(valor);
    }

    public double consultarSaldo(){
        return saldo;
    }

    public int getNumero(){
        return numero;
    }

    public String getTitular(){
        return titular;
    }

    public abstract String getTipoConta();

    public void exibirDados(){
        System.out.println("Tipo: " + getTipoConta() + " | Número: " + numero + " | Titular: " + titular + " | Saldo: " + saldo);
    }
}
