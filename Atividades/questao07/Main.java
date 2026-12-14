package com.mycompany.questao07;

public class Main {

    public static void main(String[] args){
        Banco banco = new Banco();

        Conta corrente = new ContaCorrente(1001, "Ana", 500.0);
        ContaPoupanca poupanca = new ContaPoupanca(1002, "José");
        ContaSalario salario = new ContaSalario(1003, "Amanda");

        banco.adicionarConta(corrente);
        banco.adicionarConta(poupanca);
        banco.adicionarConta(salario);

        corrente.depositar(1000.0);
        System.out.println("Saque da conta corrente: " + corrente.sacar(1200.0));
        System.out.println("Depósito inválido: " + corrente.depositar(-10.0));

        poupanca.depositar(500.0);
        System.out.println("Rendimento aplicado: " + poupanca.aplicarRendimento(0.02));
        System.out.println("Saque da conta poupança: " + poupanca.sacar(100.0));
        System.out.println("Saque inválido: " + poupanca.sacar(0.0));

        salario.depositar(1000.0);
        for(int i = 1; i <= 6; i++){
            System.out.println("Saque " + i + " da conta salário: " + salario.sacar(100.0));
        }

        System.out.println("\nContas cadastradas:");
        banco.listarContas();
    }
}
