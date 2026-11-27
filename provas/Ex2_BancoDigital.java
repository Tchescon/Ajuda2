package provas;

import java.util.Random;
import java.util.Scanner;

/*
 * EXERCÍCIO 2 - BANCO DIGITAL
 *
 * O cliente começa com saldo de R$ 1000 e 0 operações realizadas.
 *
 * 1 - Ver conta
 * 2 - Depositar : valor deve ser maior que 0.
 * 3 - Sacar     : cobra uma taxa (descontada junto com o saque). O saldo precisa cobrir valor + taxa.
 *                 Taxa: saldo 5000 ou mais -> R$ 0 | saldo 1000 a 4999 -> R$ 5 | abaixo de 1000 -> R$ 10
 * 4 - Investir  : o cliente informa um valor (maior que 0 e até o saldo). O valor sai do saldo
 *                 e volta com o resultado. Sorteio de 1 a 10:
 *                 6 ou mais -> rende 20% | caso contrário -> perde 10%
 * 5 - Extrato   : saldo, categoria, operações e o valor das últimas 5 movimentações (vetor).
 * 0 - Sair
 *
 * Categoria: saldo 5000 ou mais = Ouro | 1000 a 4999 = Prata | abaixo de 1000 = Bronze
 */
public class Ex2_BancoDigital {

    static final Scanner sc = new Scanner(System.in);
    static final Random random = new Random();

    static final int TAMANHO_HISTORICO = 5;

    static String titular;
    static int saldo = 1000;
    static int operacoes = 0;

    static int[] historico = new int[TAMANHO_HISTORICO];
    static int qtdHistorico = 0;

    // ===================== LEITURA =====================
    static int lerInteiro() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // ===================== MÉTODOS PRINCIPAIS =====================
    public static int exibirMenu() {
        System.out.println("\n========== BANCO DIGITAL ==========");
        System.out.println("Titular: " + titular + " | Categoria: " + calcularCategoria(saldo));
        System.out.println("Saldo: R$ " + saldo + " | Operações: " + operacoes);
        System.out.println("1 - Ver conta");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");
        System.out.println("4 - Investir");
        System.out.println("5 - Extrato");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
        return lerInteiro();
    }

    public static void mostrarConta(String titular, int saldo, int operacoes) {
        System.out.println("\n--- Conta ---");
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("Categoria: " + calcularCategoria(saldo));
        System.out.println("Operações realizadas: " + operacoes);
    }

    public static String calcularCategoria(int saldo) {
        if (saldo >= 5000) return "Ouro";
        if (saldo >= 1000) return "Prata";
        return "Bronze";
    }

    public static int calcularTaxaSaque(int saldo) {
        if (saldo >= 5000) return 0;
        if (saldo >= 1000) return 5;
        return 10;
    }

    // Retorna o ganho (positivo) ou a perda (negativo) do investimento
    public static int calcularRendimento(int valor, int sorteio) {
        if (sorteio >= 6) {
            return valor * 20 / 100;
        }
        return -(valor * 10 / 100);
    }

    public static void registrarHistorico(int valor) {
        if (qtdHistorico == TAMANHO_HISTORICO) {
            for (int i = 1; i < TAMANHO_HISTORICO; i++) {
                historico[i - 1] = historico[i];
            }
            historico[TAMANHO_HISTORICO - 1] = valor;
        } else {
            historico[qtdHistorico] = valor;
            qtdHistorico++;
        }
    }

    // ===================== OPÇÕES DO MENU =====================
    public static void opcaoDepositar() {
        System.out.print("Valor do depósito: R$ ");
        int valor = lerInteiro();

        if (valor <= 0) {
            System.out.println("Valor inválido!");
            return;
        }

        saldo += valor;
        operacoes++;
        registrarHistorico(valor);
        System.out.println("Depósito realizado! Saldo atual: R$ " + saldo);
    }

    public static void opcaoSacar() {
        System.out.print("Valor do saque: R$ ");
        int valor = lerInteiro();

        if (valor <= 0) {
            System.out.println("Valor inválido!");
            return;
        }

        int taxa = calcularTaxaSaque(saldo);
        if (valor + taxa > saldo) {
            System.out.println("Saldo insuficiente! Taxa de saque: R$ " + taxa);
            return;
        }

        saldo -= (valor + taxa);
        operacoes++;
        registrarHistorico(-valor);
        System.out.println("Saque realizado! Taxa: R$ " + taxa + " | Saldo atual: R$ " + saldo);
    }

    public static void opcaoInvestir() {
        System.out.print("Valor do investimento: R$ ");
        int valor = lerInteiro();

        if (valor <= 0 || valor > saldo) {
            System.out.println("Valor inválido ou saldo insuficiente!");
            return;
        }

        saldo -= valor; // o dinheiro sai antes do resultado
        int sorteio = random.nextInt(10) + 1;
        int rendimento = calcularRendimento(valor, sorteio);
        saldo += valor + rendimento;
        operacoes++;
        registrarHistorico(rendimento);

        System.out.println("Sorteio: " + sorteio);
        if (rendimento > 0) {
            System.out.println("Investimento deu certo! Lucro: R$ " + rendimento);
        } else {
            System.out.println("Investimento deu errado! Prejuízo: R$ " + (-rendimento));
        }
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public static void opcaoExtrato() {
        System.out.println("\n--- Extrato ---");
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("Categoria: " + calcularCategoria(saldo));
        System.out.println("Operações: " + operacoes);
        System.out.println("Últimas movimentações:");
        if (qtdHistorico == 0) {
            System.out.println("Nenhuma movimentação ainda.");
        } else {
            for (int i = 0; i < qtdHistorico; i++) {
                System.out.println("  " + (i + 1) + ") R$ " + historico[i]);
            }
        }
    }

    // ===================== MAIN =====================
    public static void main(String[] args) {
        System.out.print("Informe o nome do titular: ");
        titular = sc.nextLine().trim();

        int opcao;
        do {
            opcao = exibirMenu();

            switch (opcao) {
                case 1:
                    mostrarConta(titular, saldo, operacoes);
                    break;
                case 2:
                    opcaoDepositar();
                    break;
                case 3:
                    opcaoSacar();
                    break;
                case 4:
                    opcaoInvestir();
                    break;
                case 5:
                    opcaoExtrato();
                    break;
                case 0:
                    System.out.println("Obrigado por usar o banco, " + titular + "!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
