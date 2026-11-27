package provas;

import java.util.Random;
import java.util.Scanner;

/*
 * EXERCÍCIO 4 - MINERADOR
 *
 * O minerador começa com picareta nível 1, energia 100, R$ 300 e carga de minérios de R$ 0.
 *
 * 1 - Ver minerador
 * 2 - Minerar   : gasta 20 de energia (precisa ter pelo menos 20). Sorteio de 1 a 10:
 *                 desempenho = sorteio + (nível da picareta x 2)
 *                 15 ou mais -> Diamante (valor R$ 500)
 *                 10 a 14    -> Ouro     (valor R$ 200)
 *                 5 a 9      -> Ferro    (valor R$ 80)
 *                 abaixo de 5-> Pedra    (valor R$ 10)
 *                 O valor é somado na CARGA (ainda não é dinheiro).
 * 3 - Descansar : custa R$ 50 (cobrado antes), energia +40 (nunca passa de 100).
 *                 Não permitir sem saldo ou com energia cheia.
 * 4 - Melhorar picareta : custo = 300 x nível atual (cobrado ANTES). Sorteio de 1 a 10:
 *                 4 ou mais -> nível +1. Caso contrário a melhoria falha.
 *                 Nível máximo 5.
 * 5 - Vender carga : a carga vira dinheiro e zera.
 * 6 - Relatório : minerações feitas, dinheiro e valor das últimas 5 minerações (vetor).
 * 0 - Sair
 */
public class Ex4_Minerador {

    static final Scanner sc = new Scanner(System.in);
    static final Random random = new Random();

    static final int GASTO_MINERAR = 20;
    static final int CUSTO_DESCANSO = 50;
    static final int ENERGIA_MAXIMA = 100;
    static final int NIVEL_MAXIMO = 5;
    static final int TAMANHO_HISTORICO = 5;

    static String nome;
    static int picareta = 1;
    static int energia = 100;
    static int dinheiro = 300;
    static int carga = 0;
    static int mineracoes = 0;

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
        System.out.println("\n========== MINERADOR ==========");
        System.out.println("Minerador: " + nome + " | Picareta: nível " + picareta);
        System.out.println("Energia: " + energia + " | Dinheiro: R$ " + dinheiro + " | Carga: R$ " + carga);
        System.out.println("1 - Ver minerador");
        System.out.println("2 - Minerar");
        System.out.println("3 - Descansar");
        System.out.println("4 - Melhorar picareta");
        System.out.println("5 - Vender carga");
        System.out.println("6 - Relatório");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
        return lerInteiro();
    }

    public static void mostrarMinerador(String nome, int picareta, int energia, int dinheiro, int carga) {
        System.out.println("\n--- Minerador ---");
        System.out.println("Nome: " + nome);
        System.out.println("Picareta: nível " + picareta);
        System.out.println("Energia: " + energia);
        System.out.println("Dinheiro: R$ " + dinheiro);
        System.out.println("Carga: R$ " + carga);
    }

    public static int calcularDesempenho(int sorteio, int picareta) {
        return sorteio + picareta * 2;
    }

    public static int calcularValorMinerio(int desempenho) {
        if (desempenho >= 15) return 500;
        if (desempenho >= 10) return 200;
        if (desempenho >= 5) return 80;
        return 10;
    }

    public static String calcularNomeMinerio(int desempenho) {
        if (desempenho >= 15) return "Diamante";
        if (desempenho >= 10) return "Ouro";
        if (desempenho >= 5) return "Ferro";
        return "Pedra";
    }

    public static int calcularCustoMelhoria(int nivel) {
        return 300 * nivel;
    }

    // Retorna o nível da picareta depois da tentativa
    public static int melhorar(int nivel, int sorteio) {
        if (sorteio >= 4) {
            return Math.min(NIVEL_MAXIMO, nivel + 1);
        }
        return nivel;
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
    public static void opcaoMinerar() {
        if (energia < GASTO_MINERAR) {
            System.out.println("Sem energia! Descanse antes de minerar.");
            return;
        }

        energia -= GASTO_MINERAR;
        int sorteio = random.nextInt(10) + 1;
        int desempenho = calcularDesempenho(sorteio, picareta);
        int valor = calcularValorMinerio(desempenho);

        carga += valor;
        mineracoes++;
        registrarHistorico(valor);

        System.out.println("Sorteio: " + sorteio + " | Desempenho: " + desempenho);
        System.out.println("Você encontrou: " + calcularNomeMinerio(desempenho) + " | +R$ " + valor + " na carga");
        System.out.println("Energia restante: " + energia);
    }

    public static void opcaoDescansar() {
        if (energia >= ENERGIA_MAXIMA) {
            System.out.println("Energia já está cheia!");
            return;
        }
        if (dinheiro < CUSTO_DESCANSO) {
            System.out.println("Dinheiro insuficiente! Descansar custa R$ " + CUSTO_DESCANSO + ".");
            return;
        }

        dinheiro -= CUSTO_DESCANSO;
        energia = Math.min(ENERGIA_MAXIMA, energia + 40);
        System.out.println("Você descansou! Energia: " + energia + " | Dinheiro: R$ " + dinheiro);
    }

    public static void opcaoMelhorar() {
        if (picareta >= NIVEL_MAXIMO) {
            System.out.println("A picareta já está no nível máximo (5)!");
            return;
        }

        int custo = calcularCustoMelhoria(picareta);
        if (dinheiro < custo) {
            System.out.println("Dinheiro insuficiente! Melhoria custa R$ " + custo + ".");
            return;
        }

        dinheiro -= custo; // cobrado antes do resultado
        int sorteio = random.nextInt(10) + 1;
        System.out.println("Melhoria custa R$ " + custo + ". Sorteio: " + sorteio);

        int novoNivel = melhorar(picareta, sorteio);
        if (novoNivel > picareta) {
            System.out.println("Melhoria concluída! Picareta nível " + novoNivel);
        } else {
            System.out.println("A melhoria falhou! Picareta continua nível " + novoNivel);
        }
        picareta = novoNivel;
        System.out.println("Dinheiro atual: R$ " + dinheiro);
    }

    public static void opcaoVender() {
        if (carga == 0) {
            System.out.println("Sua carga está vazia!");
            return;
        }

        dinheiro += carga;
        System.out.println("Você vendeu a carga por R$ " + carga + ". Dinheiro atual: R$ " + dinheiro);
        carga = 0;
    }

    public static void opcaoRelatorio() {
        System.out.println("\n--- Relatório ---");
        System.out.println("Minerações feitas: " + mineracoes);
        System.out.println("Dinheiro atual: R$ " + dinheiro);
        System.out.println("Valor das últimas minerações:");
        if (qtdHistorico == 0) {
            System.out.println("Nenhuma mineração feita ainda.");
        } else {
            for (int i = 0; i < qtdHistorico; i++) {
                System.out.println("  " + (i + 1) + ") R$ " + historico[i]);
            }
        }
    }

    // ===================== MAIN =====================
    public static void main(String[] args) {
        System.out.print("Informe o nome do minerador: ");
        nome = sc.nextLine().trim();

        int opcao;
        do {
            opcao = exibirMenu();

            switch (opcao) {
                case 1:
                    mostrarMinerador(nome, picareta, energia, dinheiro, carga);
                    break;
                case 2:
                    opcaoMinerar();
                    break;
                case 3:
                    opcaoDescansar();
                    break;
                case 4:
                    opcaoMelhorar();
                    break;
                case 5:
                    opcaoVender();
                    break;
                case 6:
                    opcaoRelatorio();
                    break;
                case 0:
                    System.out.println("Fim do expediente, " + nome + "!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
