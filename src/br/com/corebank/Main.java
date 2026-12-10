package br.com.corebank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long deposito = 0;
        long saque = 0;
        long saldo = 0;

        System.out.println("========================================");
        System.out.println("               COREBANK                 ");
        System.out.println("         Seu banco digital              ");
        System.out.println("========================================");

        System.out.println("\n========== DADOS DO TITULAR ============");

        System.out.println("Informe o nome do titular: ");
        String nomeTitular = sc.nextLine();

        while (!nomeTitular.matches("[\\p{L} ]+") || nomeTitular.isBlank()) {
            System.out.println("[ERRO] Informe um nome válido!");
            System.out.println("Tente novamente: ");
            nomeTitular = sc.nextLine();
        }

        System.out.println("Informe o número da conta: ");
        String numeroDaConta = sc.nextLine();

        while (!numeroDaConta.matches("[0-9]{4}") || numeroDaConta.isBlank()) {
            System.out.println("[ERRO] A conta deve conter 4 dígitos numéricos!");
            System.out.println("Tente novamente: ");
            numeroDaConta = sc.nextLine();
        }

        System.out.println("Informe seu saldo: R$ ");
        String entradaSaldo = sc.nextLine();

        while (entradaSaldo.isBlank() || !entradaSaldo.matches("[0-9]+")
                || Long.parseLong(entradaSaldo) < 0) {

            System.out.println("[ERRO] Informe um valor inteiro maior ou igual a zero!");
            System.out.println("Tente novamente: ");
            entradaSaldo = sc.nextLine();
        }
        saldo = Long.parseLong(entradaSaldo);
        if (saldo >= 0) {

            System.out.println("[SUCESSO] Saldo salvo com sucesso!");
            int opcaoMenu;

            do {
                System.out.println("========================================");
                System.out.printf("Titular: %s%n", nomeTitular.toUpperCase());
                System.out.printf("Conta:   %s%n", numeroDaConta);
                System.out.println("========================================");

                System.out.println("+--------------------------------------+");
                System.out.println("|            MENU BANCÁRIO             |");
                System.out.println("+--------------------------------------+");
                System.out.println("| [1] Consultar saldo                  |");
                System.out.println("| [2] Realizar depósito                |");
                System.out.println("| [3] Realizar saque                   |");
                System.out.println("| [0] Sair                             |");
                System.out.println("+--------------------------------------+");

                System.out.println("Digite sua opção: ");
                String entradaMenu = sc.nextLine();

                while (entradaMenu.isBlank() || !entradaMenu.matches("[0-3]")) {
                    System.out.println("[ERRO] Informe uma opção numérica válida!");
                    System.out.println("Tente novamente: ");
                    entradaMenu = sc.nextLine();
                }
                opcaoMenu = Integer.parseInt(entradaMenu);

                if (opcaoMenu == 1){
                    System.out.println("\n========== CONSULTA DE SALDO ==========");
                    System.out.printf("Saldo disponível: R$ %d%n", saldo);
                    System.out.println("========================================");

                } else if (opcaoMenu ==2) {
                    System.out.println("\n========== DEPÓSITO BANCÁRIO ===========");
                    System.out.println("Informe o valor do depósito R$: ");
                    String entradaDeposito = sc.nextLine();

                    while (entradaDeposito.isBlank() || !entradaDeposito.matches("[0-9]+") || Long.parseLong(entradaDeposito) <= 0) {
                        System.out.println("[ERRO] Informe um valor numérico inteiro válido!");
                        System.out.println("Tente novamente: ");
                        entradaDeposito = sc.nextLine();
                    }

                    deposito = Long.parseLong(entradaDeposito);
                    long saldoAnterior = saldo;
                    saldo += deposito;
                    System.out.println("[SUCESSO] Depósito realizado!");
                    System.out.println("\n========== COMPROVANTE =================");

                        System.out.printf(
                                "Saldo anterior:    R$ %d%n" +
                                        "Valor depositado:  R$ %d%n" +
                                        "Saldo atualizado:  R$ %d%n",
                                saldoAnterior, deposito, saldo);

                        System.out.println("========================================");
                    } else if (opcaoMenu == 3) {
                    System.out.println("\n============ SAQUE BANCÁRIO ============");
                    System.out.println("Informe o valor do saque R$: ");
                    String entradaSaque = sc.nextLine();

                    while (entradaSaque.isBlank() || !entradaSaque.matches("[0-9]+") || Long.parseLong(entradaSaque) <= 0) {
                        System.out.println("[ERRO] Informe um valor numérico inteiro válido!");
                        System.out.println("Tente novamente: ");
                        entradaSaque = sc.nextLine();
                    }

                    saque = Long.parseLong(entradaSaque);
                    if (saque > saldo) {
                        System.out.println("[ERRO] Saldo insuficiente para realizar o saque!");
                    } else {
                        long saldoAnterior = saldo;
                        saldo -= saque;

                        System.out.println("[SUCESSO] Saque realizado!");

                        System.out.println("\n========== COMPROVANTE =================");

                        System.out.printf(
                                "Saldo anterior:    R$ %d%n" +
                                        "Valor do saque:    R$ %d%n" +
                                        "Saldo atualizado:  R$ %d%n",
                                saldoAnterior, saque, saldo);

                        System.out.println("========================================");
                    }
                }
            } while (opcaoMenu != 0);
            System.out.println("\n========================================");
            System.out.println("       Obrigado por utilizar o          ");
            System.out.println("               COREBANK!                ");
            System.out.println("========================================");
        }
        sc.close();
    }
}