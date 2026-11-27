package provas;

import java.util.Random;
import java.util.Scanner;

/*
 * EXERCÍCIO 3 - TÉCNICO DE FUTEBOL
 *
 * O técnico começa com força do time 50, 0 pontos, R$ 500 e 0 partidas.
 *
 * 1 - Ver time
 * 2 - Treinar : custa R$ 200 (cobrado ANTES). Sorteio de 1 a 10:
 *               5 ou mais -> força +4 (nunca passa de 100). Caso contrário nada muda.
 *               Não permitir sem saldo ou com força igual a 100.
 * 3 - Jogar partida : escolher a tática (1 Defensiva +2 | 2 Equilibrada +5 | 3 Ofensiva +8).
 *               desempenho = força + bônus da tática + sorte (0 a 10)
 *               O adversário tem força sorteada entre 40 e 90.
 *               diferença = desempenho - adversário
 *               diferença maior que 5   -> Vitória: 3 pontos e R$ 400
 *               diferença de -5 até 5   -> Empate : 1 ponto  e R$ 150
 *               diferença menor que -5  -> Derrota: 0 pontos e R$ 50
 *               Tática inválida não inicia a partida.
 * 4 - Consultar resultados : partidas, V/E/D, pontos, saldo e as últimas 5 partidas (vetor).
 * 0 - Sair
 */
public class Ex3_TimeFutebol {

    static final Scanner sc = new Scanner(System.in);
    static final Random random = new Random();

    static final int CUSTO_TREINO = 200;
    static final int FORCA_MAXIMA = 100;
    static final int TAMANHO_HISTORICO = 5;

    static String tecnico;
    static int forca = 50;
    static int pontos = 0;
    static int saldo = 500;
    static int partidas = 0;
    static int vitorias = 0;
    static int empates = 0;
    static int derrotas = 0;

    static int[] historico = new int[TAMANHO_HISTORICO]; // guarda 3, 1 ou 0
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
        System.out.println("\n========== TÉCNICO DE FUTEBOL ==========");
        System.out.println("Técnico: " + tecnico + " | Força: " + forca);
        System.out.println("Pontos: " + pontos + " | Saldo: R$ " + saldo);
        System.out.println("1 - Ver time");
        System.out.println("2 - Treinar time");
        System.out.println("3 - Jogar partida");
        System.out.println("4 - Consultar resultados");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
        return lerInteiro();
    }

    public static void mostrarTime(String tecnico, int forca, int pontos, int saldo, int partidas) {
        System.out.println("\n--- Time ---");
        System.out.println("Técnico: " + tecnico);
        System.out.println("Força: " + forca);
        System.out.println("Pontos: " + pontos);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("Partidas: " + partidas);
    }

    // Retorna a força depois da tentativa de treino
    public static int treinar(int forca, int sorteio) {
        if (sorteio >= 5) {
            return Math.min(FORCA_MAXIMA, forca + 4);
        }
        return forca;
    }

    // desempenho = força + bônus + sorte (0 a 10 gerada aqui)
    public static int calcularDesempenho(int forca, int bonus) {
        int sorte = random.nextInt(11);
        return forca + bonus + sorte;
    }

    // Retorna 3 (vitória), 1 (empate) ou 0 (derrota)
    public static int calcularPontos(int desempenho, int adversario) {
        int diferenca = desempenho - adversario;
        if (diferenca > 5) return 3;
        if (diferenca >= -5) return 1;
        return 0;
    }

    public static int calcularPremio(int pontosPartida) {
        if (pontosPartida == 3) return 400;
        if (pontosPartida == 1) return 150;
        return 50;
    }

    public static int bonusTatica(int tatica) {
        if (tatica == 1) return 2;
        if (tatica == 2) return 5;
        return 8;
    }

    public static String nomeResultado(int pontosPartida) {
        if (pontosPartida == 3) return "Vitória";
        if (pontosPartida == 1) return "Empate";
        return "Derrota";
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
    public static void opcaoTreinar() {
        if (forca >= FORCA_MAXIMA) {
            System.out.println("O time já está com a força máxima (100)!");
            return;
        }
        if (saldo < CUSTO_TREINO) {
            System.out.println("Saldo insuficiente! Treinar custa R$ " + CUSTO_TREINO + ".");
            return;
        }

        saldo -= CUSTO_TREINO;
        int sorteio = random.nextInt(10) + 1;
        System.out.println("Treinar custa R$ " + CUSTO_TREINO + ". Sorteio: " + sorteio);

        int novaForca = treinar(forca, sorteio);
        if (novaForca > forca) {
            System.out.println("Treino concluído! Força: " + novaForca);
        } else {
            System.out.println("Treino ruim! Força: " + novaForca);
        }
        forca = novaForca;
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public static void opcaoPartida() {
        System.out.println("\nTáticas:");
        System.out.println("1 - Defensiva (+2)");
        System.out.println("2 - Equilibrada (+5)");
        System.out.println("3 - Ofensiva (+8)");
        System.out.print("Tática: ");
        int tatica = lerInteiro();

        if (tatica < 1 || tatica > 3) {
            System.out.println("Tática inválida! A partida não foi iniciada.");
            return;
        }

        int bonus = bonusTatica(tatica);
        int adversario = random.nextInt(51) + 40;
        int desempenho = calcularDesempenho(forca, bonus);
        int sorte = desempenho - forca - bonus;
        int pontosPartida = calcularPontos(desempenho, adversario);
        int premio = calcularPremio(pontosPartida);

        pontos += pontosPartida;
        saldo += premio;
        partidas++;
        registrarHistorico(pontosPartida);

        if (pontosPartida == 3) vitorias++;
        else if (pontosPartida == 1) empates++;
        else derrotas++;

        System.out.println("Sorte: " + sorte + " | Desempenho: " + desempenho + " | Adversário: " + adversario);
        System.out.println("Resultado: " + nomeResultado(pontosPartida)
                + " | +" + pontosPartida + " pontos | +R$ " + premio);
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public static void opcaoResultados() {
        System.out.println("\n--- Resultados ---");
        System.out.println("Partidas: " + partidas);
        System.out.println("Vitórias: " + vitorias + " | Empates: " + empates + " | Derrotas: " + derrotas);
        System.out.println("Pontos: " + pontos);
        System.out.println("Saldo atual: R$ " + saldo);
        System.out.println("Últimas partidas:");
        if (qtdHistorico == 0) {
            System.out.println("Nenhuma partida disputada ainda.");
        } else {
            for (int i = 0; i < qtdHistorico; i++) {
                System.out.println("  " + (i + 1) + ") " + nomeResultado(historico[i]));
            }
        }
    }

    // ===================== MAIN =====================
    public static void main(String[] args) {
        System.out.print("Informe o nome do técnico: ");
        tecnico = sc.nextLine().trim();

        int opcao;
        do {
            opcao = exibirMenu();

            switch (opcao) {
                case 1:
                    mostrarTime(tecnico, forca, pontos, saldo, partidas);
                    break;
                case 2:
                    opcaoTreinar();
                    break;
                case 3:
                    opcaoPartida();
                    break;
                case 4:
                    opcaoResultados();
                    break;
                case 0:
                    System.out.println("Fim de jogo, professor " + tecnico + "!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
