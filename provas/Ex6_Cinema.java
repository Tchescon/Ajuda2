package provas;

import java.util.Scanner;

/*
 * EXERCÍCIO 6 - CINEMA (matriz / vetor de duas dimensões)
 *
 * A sala tem 5 fileiras e 8 poltronas por fileira. A matriz guarda o valor pago por poltrona
 * (0 = livre). O caixa começa em R$ 0.
 *
 * Preço da poltrona: fileiras 1 e 2 -> R$ 30 | fileiras 3 a 5 -> R$ 20
 * Tipo do ingresso : 1 - Inteira (preço cheio) | 2 - Meia (50% do preço)
 *
 * 1 - Mapa da sala    : mostrar L (livre) ou X (ocupada) para cada poltrona.
 * 2 - Comprar ingresso: escolher fileira (1 a 5), poltrona (1 a 8) e tipo. Não permitir poltrona
 *                       ocupada nem posições inválidas. O valor entra no caixa.
 * 3 - Cancelar compra : escolher fileira e poltrona ocupada. Devolve 80% do valor pago (sai do caixa).
 * 4 - Relatório       : poltronas ocupadas, livres, caixa e a fileira com mais poltronas ocupadas.
 * 0 - Sair
 */
public class Ex6_Cinema {

    static final Scanner sc = new Scanner(System.in);

    static final int FILEIRAS = 5;
    static final int POLTRONAS = 8;

    static int[][] sala = new int[FILEIRAS][POLTRONAS]; // 0 = livre; senão, valor pago
    static int caixa = 0;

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
        System.out.println("\n========== CINEMA ==========");
        System.out.println("Caixa: R$ " + caixa + " | Ocupadas: " + contarOcupadas());
        System.out.println("1 - Mapa da sala");
        System.out.println("2 - Comprar ingresso");
        System.out.println("3 - Cancelar compra");
        System.out.println("4 - Relatório");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
        return lerInteiro();
    }

    public static void mostrarMapa() {
        System.out.println("\n        TELA");
        System.out.print("   ");
        for (int c = 1; c <= POLTRONAS; c++) {
            System.out.print(c + " ");
        }
        System.out.println();
        for (int f = 0; f < FILEIRAS; f++) {
            System.out.print((f + 1) + "  ");
            for (int c = 0; c < POLTRONAS; c++) {
                System.out.print((sala[f][c] == 0 ? "L" : "X") + " ");
            }
            System.out.println();
        }
    }

    // fileira de 1 a 5 (já como o usuário digitou)
    public static int calcularPreco(int fileira, int tipo) {
        int preco = (fileira <= 2) ? 30 : 20;
        if (tipo == 2) {
            return preco / 2;
        }
        return preco;
    }

    public static int calcularReembolso(int valorPago) {
        return valorPago * 80 / 100;
    }

    public static int contarOcupadas() {
        int total = 0;
        for (int f = 0; f < FILEIRAS; f++) {
            total += contarOcupadasNaFileira(f);
        }
        return total;
    }

    public static int contarOcupadasNaFileira(int fileira) {
        int total = 0;
        for (int c = 0; c < POLTRONAS; c++) {
            if (sala[fileira][c] != 0) {
                total++;
            }
        }
        return total;
    }

    // Retorna a posição (0 a 4) da fileira com mais poltronas ocupadas
    public static int fileiraMaisOcupada() {
        int melhor = 0;
        for (int f = 1; f < FILEIRAS; f++) {
            if (contarOcupadasNaFileira(f) > contarOcupadasNaFileira(melhor)) {
                melhor = f;
            }
        }
        return melhor;
    }

    public static boolean posicaoValida(int fileira, int poltrona) {
        return fileira >= 1 && fileira <= FILEIRAS && poltrona >= 1 && poltrona <= POLTRONAS;
    }

    // ===================== OPÇÕES DO MENU =====================
    public static void opcaoComprar() {
        mostrarMapa();
        System.out.print("Fileira (1 a " + FILEIRAS + "): ");
        int fileira = lerInteiro();
        System.out.print("Poltrona (1 a " + POLTRONAS + "): ");
        int poltrona = lerInteiro();

        if (!posicaoValida(fileira, poltrona)) {
            System.out.println("Posição inválida!");
            return;
        }
        if (sala[fileira - 1][poltrona - 1] != 0) {
            System.out.println("Poltrona ocupada!");
            return;
        }

        System.out.print("Tipo (1 - Inteira | 2 - Meia): ");
        int tipo = lerInteiro();
        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo inválido! A compra não foi realizada.");
            return;
        }

        int valor = calcularPreco(fileira, tipo);
        sala[fileira - 1][poltrona - 1] = valor;
        caixa += valor;
        System.out.println("Ingresso comprado! Fileira " + fileira + ", poltrona " + poltrona
                + " | R$ " + valor);
    }

    public static void opcaoCancelar() {
        System.out.print("Fileira: ");
        int fileira = lerInteiro();
        System.out.print("Poltrona: ");
        int poltrona = lerInteiro();

        if (!posicaoValida(fileira, poltrona)) {
            System.out.println("Posição inválida!");
            return;
        }
        int pago = sala[fileira - 1][poltrona - 1];
        if (pago == 0) {
            System.out.println("Essa poltrona está livre, nada a cancelar!");
            return;
        }

        int reembolso = calcularReembolso(pago);
        caixa -= reembolso;
        sala[fileira - 1][poltrona - 1] = 0;
        System.out.println("Compra cancelada! Reembolso: R$ " + reembolso + " | Caixa: R$ " + caixa);
    }

    public static void opcaoRelatorio() {
        int ocupadas = contarOcupadas();
        System.out.println("\n--- Relatório ---");
        System.out.println("Poltronas ocupadas: " + ocupadas);
        System.out.println("Poltronas livres: " + (FILEIRAS * POLTRONAS - ocupadas));
        System.out.println("Caixa: R$ " + caixa);
        if (ocupadas > 0) {
            int f = fileiraMaisOcupada();
            System.out.println("Fileira mais ocupada: " + (f + 1) + " (" + contarOcupadasNaFileira(f) + ")");
        }
    }

    // ===================== MAIN =====================
    public static void main(String[] args) {
        int opcao;
        do {
            opcao = exibirMenu();

            switch (opcao) {
                case 1:
                    mostrarMapa();
                    break;
                case 2:
                    opcaoComprar();
                    break;
                case 3:
                    opcaoCancelar();
                    break;
                case 4:
                    opcaoRelatorio();
                    break;
                case 0:
                    System.out.println("Sessão encerrada. Bom filme!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
