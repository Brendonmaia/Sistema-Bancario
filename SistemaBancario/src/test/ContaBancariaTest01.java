package test;

import dominio.ContaBancaria;

public class ContaBancariaTest01 {
    public static void main(String[] args) {
        ContaBancaria conta01 = new ContaBancaria();
        conta01.setTitular("Rafael");
        conta01.setNumeroConta(1001);

        ContaBancaria conta02 = new ContaBancaria();
        conta02.setTitular("Ana");
        conta02.setNumeroConta(1002);

        conta01.depositar(1000.00);
        conta01.sacar(350.00);
        conta02.depositar(500.00);

        System.out.println("========== CONTA 01 ==========");
        conta01.exibirDados();

        System.out.println("\n========== CONTA 02 ==========");
        conta02.exibirDados();

        System.out.println("\n--- Testando operações inválidas ---");
        conta01.depositar(-100);
        conta01.sacar(5000);
        conta02.depositar(0);
        conta02.sacar(-50);

        System.out.println("\n--- Desafio extra: Rafael transfere R$ 150,00 para Ana ---");
        conta01.transferir(conta02, 150.00);

        System.out.println("\n========== SALDOS APÓS TRANSFERÊNCIA ==========");
        System.out.printf("%s: R$ %.2f%n", conta01.getTitular(), conta01.getSaldo());
        System.out.printf("%s: R$ %.2f%n", conta02.getTitular(), conta02.getSaldo());

        // Tentativa de acesso direto (descomente para ver o erro de compilação):
        // conta01.saldo = 999999;
    }
}