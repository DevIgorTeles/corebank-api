package br.com.corebank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long deposito = 0;
        long saque = 0;

        System.out.println("========================================");
        System.out.println("               COREBANK                 ");
        System.out.println("         Seu banco digital              ");
        System.out.println("========================================");

        System.out.println("\n========== DADOS DO TITULAR ============");

        System.out.println("Informe o nome do titular: ");
        String nomeTitular = sc.nextLine();

        if (!nomeTitular.matches("[\\p{L} ]+") || nomeTitular.isBlank()) {
            System.out.println("\n[ERRO] Informe um nome válido!");
            sc.close();
            return;
        }

        System.out.println("Informe o número da conta: ");
        String numeroDaConta = sc.nextLine();

        if (!numeroDaConta.matches("[0-9]{4}")) {
            System.out.println("\n[ERRO] A conta deve conter 4 dígitos numéricos!");
            sc.close();
            return;
        }

        System.out.println("Informe seu saldo: R$ ");

        if (!sc.hasNextLong()) {
            System.out.println("\n[ERRO] Informe um valor numérico inteiro válido!");
            sc.close();
            return;
        }

        long saldo = sc.nextLong();

        if (saldo >= 0) {

            System.out.println("\n[SUCESSO] Saldo salvo com sucesso!");
            int opcaoMenu;

            do {
                System.out.println("\n========================================");
                System.out.printf("Titular: %s%n", nomeTitular.toUpperCase());
                System.out.printf("Conta:   %s%n", numeroDaConta);
                System.out.println("========================================");

                System.out.println("\n+--------------------------------------+");
                System.out.println("|            MENU BANCÁRIO             |");
                System.out.println("+--------------------------------------+");
                System.out.println("| [1] Consultar saldo                  |");
                System.out.println("| [2] Realizar depósito                |");
                System.out.println("| [3] Realizar saque                   |");
                System.out.println("| [0] Sair                             |");
                System.out.println("+--------------------------------------+");

                System.out.println("\nDigite sua opção: ");

                if (!sc.hasNextInt()) {
                    System.out.println("\n[ERRO] Informe uma opção numérica válida!");
                    sc.close();
                    return;
                }
                opcaoMenu = sc.nextInt();
                if (opcaoMenu == 1){
                    System.out.println("\n========== CONSULTA DE SALDO ==========");
                    System.out.printf("Saldo disponível: R$ %d%n", saldo);
                    System.out.println("========================================");

                } else if (opcaoMenu ==2) {
                    System.out.println("\n========== DEPÓSITO BANCÁRIO ===========");
                    System.out.println("Informe o valor do depósito R$: ");

                    if (!sc.hasNextLong()) {
                        System.out.println("\n[ERRO] Informe um valor numérico inteiro válido!");
                        sc.close();
                        return;
                    }

                    deposito = sc.nextLong();

                    if (deposito <= 0) {
                        System.out.println("\n[ERRO] O valor do depósito deve ser maior que zero!");
                    } else {
                        long saldoAnterior = saldo;
                        saldo += deposito;

                        System.out.println("\n[SUCESSO] Depósito realizado!");

                        System.out.println("\n========== COMPROVANTE =================");

                        System.out.printf(
                                "Saldo anterior:    R$ %d%n" +
                                        "Valor depositado:  R$ %d%n" +
                                        "Saldo atualizado:  R$ %d%n",
                                saldoAnterior, deposito, saldo);

                        System.out.println("========================================");
                    }
                } else if (opcaoMenu == 3) {
                    System.out.println("\n============ SAQUE BANCÁRIO ============");
                    System.out.println("Informe o valor do saque R$: ");

                    if (!sc.hasNextLong()) {
                        System.out.println("\n[ERRO] Informe um valor numérico inteiro válido!");
                        sc.close();
                        return;
                    }

                    saque = sc.nextLong();

                    if (saque <= 0) {
                        System.out.println("\n[ERRO] O valor do saque deve ser maior que zero!");
                    } else if (saque > saldo) {
                        System.out.println("\n[ERRO] Saldo insuficiente para realizar o saque!");
                    } else {
                        long saldoAnterior = saldo;
                        saldo -= saque;

                        System.out.println("\n[SUCESSO] Saque realizado!");

                        System.out.println("\n========== COMPROVANTE =================");

                        System.out.printf(
                                "Saldo anterior:    R$ %d%n" +
                                        "Valor do saque:    R$ %d%n" +
                                        "Saldo atualizado:  R$ %d%n",
                                saldoAnterior, saque, saldo);

                        System.out.println("========================================");
                    }
                }else if (opcaoMenu !=0) {
                    System.out.println("\n[ERRO] Selecione uma opção entre 0 e 3!");
                }
            } while (opcaoMenu != 0);
            System.out.println("\n========================================");
            System.out.println("       Obrigado por utilizar o          ");
            System.out.println("               COREBANK!                ");
            System.out.println("========================================");
            sc. close();
        } else {
            System.out.println("\n[ERRO] O saldo inicial não pode ser negativo!");
        }
        sc.close();
    }
}