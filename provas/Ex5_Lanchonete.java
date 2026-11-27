package provas;

import java.util.Scanner;

/*
 * EXERCÍCIO 5 - LANCHONETE (vetores paralelos)
 *
 * A lanchonete começa com R$ 200 no caixa e 0 vendas. Existem 4 produtos guardados em vetores
 * paralelos (mesma posição = mesmo produto): nomes, preços e estoque (começa com 10 de cada).
 *
 * 1 - Ver cardápio : mostrar número, nome, preço e estoque de cada produto (use um laço for).
 * 2 - Vender       : escolher o produto (número válido) e a quantidade (maior que 0 e até o estoque).
 *                    total = preço x quantidade. Desconto sobre o total:
 *                    total 100 ou mais -> 10% | total 50 a 99 -> 5% | abaixo de 50 -> sem desconto
 *                    O valor final entra no caixa, o estoque diminui e o número de vendas aumenta.
 * 3 - Repor estoque: escolher o produto e a quantidade. Custo = 60% do preço x quantidade
 *                    (cobrado do caixa). Não permitir sem saldo suficiente.
 * 4 - Relatório    : caixa, vendas, produto com MENOR estoque e valor das últimas 5 vendas (vetor).
 * 0 - Sair
 */
public class Ex5_Lanchonete {

    static final Scanner sc = new Scanner(System.in);

    static final int TAMANHO_HISTORICO = 5;

    static String[] produtos = {"X-Burger", "X-Salada", "Refrigerante", "Batata Frita"};
    static int[] precos = {20, 22, 8, 12};
    static int[] estoque = {10, 10, 10, 10};

    static int caixa = 200;
    static int vendas = 0;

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
        System.out.println("\n========== LANCHONETE ==========");
        System.out.println("Caixa: R$ " + caixa + " | Vendas: " + vendas);
        System.out.println("1 - Ver cardápio");
        System.out.println("2 - Vender");
        System.out.println("3 - Repor estoque");
        System.out.println("4 - Relatório");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
        return lerInteiro();
    }

    public static void mostrarCardapio() {
        System.out.println("\n--- Cardápio ---");
        for (int i = 0; i < produtos.length; i++) {
            System.out.println((i + 1) + " - " + produtos[i]
                    + " | R$ " + precos[i] + " | Estoque: " + estoque[i]);
        }
    }

    // Retorna o percentual de desconto
    public static int calcularDesconto(int total) {
        if (total >= 100) return 10;
        if (total >= 50) return 5;
        return 0;
    }

    public static int calcularTotalFinal(int total, int percentual) {
        return total - (total * percentual / 100);
    }

    public static int calcularCustoReposicao(int preco, int quantidade) {
        return (preco * 60 / 100) * quantidade;
    }

    // Retorna a posição do produto com menor estoque
    public static int encontrarMenorEstoque() {
        int posicao = 0;
        for (int i = 1; i < estoque.length; i++) {
            if (estoque[i] < estoque[posicao]) {
                posicao = i;
            }
        }
        return posicao;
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

    // Pede o número do produto e devolve a posição no vetor (ou -1 se inválido)
    public static int escolherProduto() {
        mostrarCardapio();
        System.out.print("Número do produto: ");
        int numero = lerInteiro();
        if (numero < 1 || numero > produtos.length) {
            System.out.println("Produto inválido!");
            return -1;
        }
        return numero - 1;
    }

    // ===================== OPÇÕES DO MENU =====================
    public static void opcaoVender() {
        int pos = escolherProduto();
        if (pos == -1) {
            return;
        }

        System.out.print("Quantidade: ");
        int quantidade = lerInteiro();
        if (quantidade <= 0 || quantidade > estoque[pos]) {
            System.out.println("Quantidade inválida ou estoque insuficiente!");
            return;
        }

        int total = precos[pos] * quantidade;
        int desconto = calcularDesconto(total);
        int totalFinal = calcularTotalFinal(total, desconto);

        estoque[pos] -= quantidade;
        caixa += totalFinal;
        vendas++;
        registrarHistorico(totalFinal);

        System.out.println("Total: R$ " + total + " | Desconto: " + desconto + "% | A pagar: R$ " + totalFinal);
        System.out.println("Venda concluída! Caixa atual: R$ " + caixa);
    }

    public static void opcaoRepor() {
        int pos = escolherProduto();
        if (pos == -1) {
            return;
        }

        System.out.print("Quantidade para repor: ");
        int quantidade = lerInteiro();
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida!");
            return;
        }

        int custo = calcularCustoReposicao(precos[pos], quantidade);
        if (custo > caixa) {
            System.out.println("Caixa insuficiente! Custo da reposição: R$ " + custo);
            return;
        }

        caixa -= custo;
        estoque[pos] += quantidade;
        System.out.println("Reposição feita! Custo: R$ " + custo + " | Caixa atual: R$ " + caixa);
    }

    public static void opcaoRelatorio() {
        int menor = encontrarMenorEstoque();

        System.out.println("\n--- Relatório ---");
        System.out.println("Caixa: R$ " + caixa);
        System.out.println("Vendas realizadas: " + vendas);
        System.out.println("Menor estoque: " + produtos[menor] + " (" + estoque[menor] + " unidades)");
        System.out.println("Valor das últimas vendas:");
        if (qtdHistorico == 0) {
            System.out.println("Nenhuma venda realizada ainda.");
        } else {
            for (int i = 0; i < qtdHistorico; i++) {
                System.out.println("  " + (i + 1) + ") R$ " + historico[i]);
            }
        }
    }

    // ===================== MAIN =====================
    public static void main(String[] args) {
        int opcao;
        do {
            opcao = exibirMenu();

            switch (opcao) {
                case 1:
                    mostrarCardapio();
                    break;
                case 2:
                    opcaoVender();
                    break;
                case 3:
                    opcaoRepor();
                    break;
                case 4:
                    opcaoRelatorio();
                    break;
                case 0:
                    System.out.println("Lanchonete fechada. Bom descanso!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
