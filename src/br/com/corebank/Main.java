package br.com.corebank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IO.println("================================\n" +
                "         COREBANK\n" +
                "================================");

        IO.println("Bem-vindo ao CoreBank!");
        IO.println("Informe o nome do titular: ");
        String nomeTitular = sc.nextLine();
        IO.println("Informe o número da conta: ");
        int numeroDaConta = sc.nextInt();
        IO.println("Informe o saldo: ");
        long saldoDaConta = sc.nextLong();

        IO.println("================================\n" +
                "         DADOS DA CONTA\n" +
                "================================");

        System.out.printf("Titular: %s\nConta: %04d\nSaldo: R$ %d\n", nomeTitular.toUpperCase(),numeroDaConta,saldoDaConta);


sc.close();
    }
}
