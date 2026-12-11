package br.com.corebank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long saldo;
        long deposito;
        long saque;
        long totalDepositado = 0;
        long totalSacado = 0;
        long saldoAnterior;

        int contagemDepositos = 0;
        int contagemSaques = 0;
        int opcaoMenu;


        exibirApresentacao();
        String nomeTitular = validarNome(sc).toUpperCase().trim();
        String numeroDaConta = validarConta(sc);
        String entradaSaldo = validarSaldo(sc);
        saldo = Long.parseLong(entradaSaldo);

        long saldoInicial = saldo;
        System.out.println("\n[SUCESSO] Conta registrada com sucesso!");
        do {
            System.out.println("\n========================================");
            System.out.printf("Titular: %s%n", nomeTitular);
            System.out.printf("Conta:   %s%n", numeroDaConta);
            System.out.println("========================================");
            exibirMenu();
            System.out.println("\nDigite sua opção: ");


            String entradaMenu = validarEntradaMenu(sc);
            opcaoMenu = Integer.parseInt(entradaMenu);

            if (opcaoMenu == 1) {
                consultarSaldo(saldo);

            } else if (opcaoMenu == 2) {
                System.out.println("\n========== DEPÓSITO BANCÁRIO ===========");
                String entradaDeposito = validarDeposito(sc);

                deposito = Long.parseLong(entradaDeposito);
                saldoAnterior = saldo;

                saldo += deposito;
                contagemDepositos++;
                totalDepositado += deposito;

                System.out.println("\n[SUCESSO] Depósito realizado!");

                System.out.println("\n======= COMPROVANTE DE DEPÓSITO ========");

                System.out.printf(
                        "Saldo anterior:    R$ %d%n" +
                                "Valor depositado:  R$ %d%n" +
                                "Saldo atualizado:  R$ %d%n",
                        saldoAnterior, deposito, saldo
                );

                System.out.println("========================================");

            } else if (opcaoMenu == 3) {

                System.out.println("\n============ SAQUE BANCÁRIO ============");
                String entradaSaque = validarEntradaSaque(sc);
                saque = Long.parseLong(entradaSaque);

                if (!validaSaque(saque,saldo) == false) {
                    saldoAnterior = saldo;
                    saldo -= saque;
                    contagemSaques++;
                    totalSacado += saque;
                    System.out.println("\n[SUCESSO] Saque realizado!");
                    System.out.println("\n========= COMPROVANTE DE SAQUE =========");
                    System.out.printf(
                            "Saldo anterior:    R$ %d%n" +
                                    "Valor do saque:    R$ %d%n" +
                                    "Saldo atualizado:  R$ %d%n",
                            saldoAnterior, saque, saldo
                    );

                    System.out.println("========================================");
                }
            } else if (opcaoMenu == 4) {

                long totalEmprestimo =Long.parseLong(validarValorEmprestimo(sc)); ;
                int qtdParcelas = Integer.parseInt(validarParcelas(sc));

                System.out.println("========================================");
                System.out.println("           RESULTADO DA SIMULAÇÃO            ");
                System.out.println("========================================");
                simularEmprestimo(totalEmprestimo,qtdParcelas);
            }
        } while(opcaoMenu !=0);
        exibirResumo(nomeTitular,numeroDaConta,saldoInicial,contagemDepositos,totalDepositado,contagemSaques,totalSacado,saldo);

        System.out.println("\n========================================");
        System.out.println("          SESSÃO ENCERRADA              ");
        System.out.println("    Obrigado por utilizar o CoreBank!   ");
        System.out.println("========================================");

        sc.close();
    }

    public static void exibirApresentacao() {
        System.out.println("========================================");
        System.out.println("               COREBANK                 ");
        System.out.println("          Seu banco digital             ");
        System.out.println("========================================");

        System.out.println("\n========== DADOS DO TITULAR ============");
    }

    public static void exibirMenu() {
        System.out.println("+--------------------------------------+");
        System.out.println("|            MENU BANCÁRIO             |");
        System.out.println("+--------------------------------------+");
        System.out.println("| [1] Consultar saldo                  |");
        System.out.println("| [2] Realizar depósito                |");
        System.out.println("| [3] Realizar saque                   |");
        System.out.println("| [4] Simular empréstimo               |");
        System.out.println("| [0] Encerrar sessão                  |");
        System.out.println("+--------------------------------------+");
    }

    public static String validarNome(Scanner sc) {
        System.out.println("Informe o nome do titular: ");
        String nomeTitular = sc.nextLine();

        while (!nomeTitular.matches("[\\p{L} ]+") || nomeTitular.isBlank()) {
            System.out.println("[ERRO] Informe um nome válido!");
            System.out.println("Tente novamente: ");
            nomeTitular = sc.nextLine();
        }

        return nomeTitular;
    }

    public static String validarConta(Scanner sc) {
        System.out.println("Informe o número da conta: ");
        String numeroDaConta = sc.nextLine();
        while (!numeroDaConta.matches("[0-9]{4}")) {
            System.out.println("[ERRO] A conta deve conter 4 dígitos numéricos!");
            System.out.println("Tente novamente: ");
            numeroDaConta = sc.nextLine();
        }
        return numeroDaConta;
    }

    public static String validarSaldo(Scanner sc) {
        System.out.println("Informe seu saldo inicial: R$ ");
        String entradaSaldo = sc.nextLine();
        while (!entradaSaldo.matches("[0-9]+")) {
            System.out.println("[ERRO] Informe um valor inteiro maior ou igual a zero!");
            System.out.println("Tente novamente: ");
            entradaSaldo = sc.nextLine();
        }
        return entradaSaldo;
    }

    public static String validarEntradaMenu(Scanner sc) {
        String entradaMenu = sc.nextLine();
        while (!entradaMenu.matches("[0-4]")) {
            System.out.println("[ERRO] Selecione uma opção entre 0 e 4!");
            System.out.println("Tente novamente: ");
            entradaMenu = sc.nextLine();
        }
        return entradaMenu;
    }

    public static void consultarSaldo(Long saldo) {
        System.out.println("\n========== CONSULTA DE SALDO ===========");
        System.out.printf("Saldo disponível: R$ %d%n", saldo);
        System.out.println("========================================");
    }

    public static String validarDeposito(Scanner sc) {
        System.out.println("Informe o valor do depósito R$: ");
        String entradaDeposito = sc.nextLine();
        while (!entradaDeposito.matches("[0-9]+")
                || Long.parseLong(entradaDeposito) <= 0) {
            System.out.println("[ERRO] Informe um valor inteiro maior que zero!");
            System.out.println("Tente novamente: ");
            entradaDeposito = sc.nextLine();
        }
        return entradaDeposito;
    }

    public static String validarEntradaSaque(Scanner sc) {
        System.out.println("Informe o valor do saque R$: ");
        String entradaSaque = sc.nextLine();
        while (!entradaSaque.matches("[0-9]+")
                || Long.parseLong(entradaSaque) <= 0) {
            System.out.println("[ERRO] Informe um valor inteiro maior que zero!");
            System.out.println("Tente novamente: ");
            entradaSaque = sc.nextLine();
        }
        return entradaSaque;
    }

    public static boolean validaSaque(long saque, long saldo) {
        if (saque > saldo) {
            System.out.println("\n[ERRO] Saldo insuficiente para realizar o saque!");
            return false;
        }
        return true;
    }

    public static void exibirResumo (String nomeTitular, String numeroDaConta, long saldoInicial, int contagemDepositos, long totalDepositado, int contagemSaques, long totalSacado, long saldo){
        System.out.println("\n========================================");
        System.out.println("           RESUMO DA SESSÃO             ");
        System.out.println("========================================");

        System.out.printf("Titular:               %s%n",nomeTitular);
        System.out.printf("Conta:                 %s%n",numeroDaConta);

        System.out.println("----------------------------------------");
        System.out.printf("Saldo inicial:         R$ %d%n",saldoInicial);

        System.out.println("\n--------------- DEPÓSITOS --------------");

        System.out.printf("Depósitos realizados:  %d%n",contagemDepositos);
        System.out.printf("Total depositado:      R$ %d%n",totalDepositado);

        System.out.println("\n---------------- SAQUES ----------------");

        System.out.printf("Saques realizados:     %d%n",contagemSaques);
        System.out.printf("Total sacado:          R$ %d%n",totalSacado);

        System.out.println("----------------------------------------");

        System.out.printf("Total de operações:    %d%n",
                contagemDepositos +contagemSaques);

        System.out.printf("Saldo final:           R$ %d%n",saldo);
    }

    public static String validarValorEmprestimo(Scanner sc){
        System.out.println("========================================");
        System.out.println("           SIMULAÇÃO DE EMPRÉSTIMO             ");
        System.out.println("========================================");
        System.out.println("Informe o valor do emprestimo (Min: R$500");
        String valorEmprestimo = sc.nextLine();
        while (!valorEmprestimo.matches("[0-9]+")
                || Long.parseLong(valorEmprestimo) < 500) {

            System.out.println("[ERRO] O valor mínimo do empréstimo é de R$ 500");
            System.out.println("Tente novamente: ");
            valorEmprestimo = sc.nextLine();
        }
        return valorEmprestimo;
    }
    public static String validarParcelas(Scanner sc) {
        System.out.println("Informe a quantidade de parcelas do emprestimo (MAX: 48x)");
        String quantidadeDeParcelasEmprestimo = sc.nextLine();
        while (!quantidadeDeParcelasEmprestimo.matches("[0-9]{1,2}")
                || Integer.parseInt(quantidadeDeParcelasEmprestimo) <= 0
                || Integer.parseInt(quantidadeDeParcelasEmprestimo) > 48) {
            System.out.println("[ERRO] Informe uma parcela válida!");
            System.out.println("Tente novamente: ");
            quantidadeDeParcelasEmprestimo = sc.nextLine();
        }
        return quantidadeDeParcelasEmprestimo;
    }
    public static void simularEmprestimo(long totalEmprestimo, int qtdParcelas) {
        System.out.printf("Valor solicitado %d%nQuantidade de parcelas: %d%n", totalEmprestimo, qtdParcelas);
        long resultadoEmprestimo = totalEmprestimo / qtdParcelas;
        for (int i = 1; i <= qtdParcelas; i++) {

            if (i == qtdParcelas) {
                resultadoEmprestimo += totalEmprestimo % qtdParcelas;
            }
            System.out.printf("Parcela %02d/%02d: R$ %d%n",
                    i, qtdParcelas, resultadoEmprestimo);
        }
        System.out.println("========================================");
        System.out.println("           NÃO HOUVE CONTRATAÇÃO            ");
    }
}