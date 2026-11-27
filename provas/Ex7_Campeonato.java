package provas;

import java.util.Random;
import java.util.Scanner;

/*
 * EXERCÍCIO 7 - CAMPEONATO DE F1 (vários pilotos, ordenação e busca)
 *
 * Há 4 pilotos em vetores paralelos (nomes, habilidades, pontos). O piloto da posição 0 é o do
 * usuário (nome informado no início, habilidade 50). O usuário começa com R$ 500 e 0 corridas.
 *
 * 1 - Classificação : mostrar os pilotos ordenados por pontos (do maior para o menor).
 * 2 - Treinar       : custa R$ 300 (cobrado antes). Sorteio de 1 a 10: 6 ou mais -> habilidade +5
 *                     (máximo 100). Só treina o piloto do usuário. Sem saldo ou com 100, não treina.
 * 3 - Correr        : o usuário escolhe a estratégia (1 +0 | 2 +5 | 3 +10). Estratégia inválida
 *                     não inicia. Cada piloto tem desempenho = habilidade + sorte (0 a 10); o do
 *                     usuário soma também o bônus. A ordem de chegada é do maior desempenho
 *                     para o menor. Pontos por posição: 1º 25 | 2º 18 | 3º 15 | 4º 10.
 *                     O usuário recebe prêmio pela posição: 1º R$ 1000 | 2º R$ 700 | 3º R$ 500 | 4º R$ 300.
 * 4 - Buscar piloto : digitar o nome (sem diferenciar maiúsculas/minúsculas) e mostrar os dados.
 * 0 - Sair
 */
public class Ex7_Campeonato {

    static final Scanner sc = new Scanner(System.in);
    static final Random random = new Random();

    static final int CUSTO_TREINO = 300;
    static final int[] PONTOS_POSICAO = {25, 18, 15, 10};
    static final int[] PREMIO_POSICAO = {1000, 700, 500, 300};

    static String[] nomes = {"", "Max", "Lewis", "Charles"};  // posição 0 = jogador (preenchido no main)
    static int[] habilidades = {50, 60, 55, 52};
    static int[] pontos = {0, 0, 0, 0};

    static int saldo = 500;
    static int corridas = 0;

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
        System.out.println("\n========== CAMPEONATO F1 ==========");
        System.out.println("Piloto: " + nomes[0] + " | Habilidade: " + habilidades[0]);
        System.out.println("Pontos: " + pontos[0] + " | Saldo: R$ " + saldo + " | Corridas: " + corridas);
        System.out.println("1 - Classificação");
        System.out.println("2 - Treinar meu piloto");
        System.out.println("3 - Correr");
        System.out.println("4 - Buscar piloto");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
        return lerInteiro();
    }

    // Devolve as POSIÇÕES do vetor ordenadas do maior valor para o menor (bubble sort)
    public static int[] ordenarPosicoes(int[] valores) {
        int[] ordem = new int[valores.length];
        for (int i = 0; i < ordem.length; i++) {
            ordem[i] = i;
        }
        for (int i = 0; i < ordem.length - 1; i++) {
            for (int j = 0; j < ordem.length - 1 - i; j++) {
                if (valores[ordem[j]] < valores[ordem[j + 1]]) {
                    int temp = ordem[j];
                    ordem[j] = ordem[j + 1];
                    ordem[j + 1] = temp;
                }
            }
        }
        return ordem;
    }

    // Retorna a posição do piloto com esse nome, ou -1 se não achar
    public static int buscarPiloto(String nomeBuscado) {
        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].equalsIgnoreCase(nomeBuscado)) {
                return i;
            }
        }
        return -1;
    }

    // Retorna a habilidade depois da tentativa de treino
    public static int treinar(int habilidade, int sorteio) {
        if (sorteio >= 6) {
            return Math.min(100, habilidade + 5);
        }
        return habilidade;
    }

    public static int bonusEstrategia(int estrategia) {
        if (estrategia == 1) return 0;
        if (estrategia == 2) return 5;
        return 10;
    }

    public static int calcularDesempenho(int habilidade, int bonus) {
        return habilidade + bonus + random.nextInt(11);
    }

    // ===================== OPÇÕES DO MENU =====================
    public static void mostrarClassificacao() {
        int[] ordem = ordenarPosicoes(pontos);
        System.out.println("\n--- Classificação ---");
        for (int i = 0; i < ordem.length; i++) {
            int p = ordem[i];
            System.out.println((i + 1) + "º " + nomes[p] + " - " + pontos[p] + " pontos");
        }
    }

    public static void opcaoTreinar() {
        if (habilidades[0] >= 100) {
            System.out.println("Habilidade já está no máximo (100)!");
            return;
        }
        if (saldo < CUSTO_TREINO) {
            System.out.println("Saldo insuficiente! Treinar custa R$ " + CUSTO_TREINO + ".");
            return;
        }

        saldo -= CUSTO_TREINO;
        int sorteio = random.nextInt(10) + 1;
        int nova = treinar(habilidades[0], sorteio);
        System.out.println("Treinar custa R$ " + CUSTO_TREINO + ". Sorteio: " + sorteio);
        if (nova > habilidades[0]) {
            System.out.println("Treinamento concluído! Habilidade: " + nova);
        } else {
            System.out.println("Treinamento falhou! Habilidade: " + nova);
        }
        habilidades[0] = nova;
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public static void opcaoCorrer() {
        System.out.println("Estratégias: 1 - Conservadora (+0) | 2 - Equilibrada (+5) | 3 - Agressiva (+10)");
        System.out.print("Estratégia: ");
        int estrategia = lerInteiro();
        if (estrategia < 1 || estrategia > 3) {
            System.out.println("Estratégia inválida! A corrida não foi iniciada.");
            return;
        }

        int[] desempenhos = new int[nomes.length];
        for (int i = 0; i < nomes.length; i++) {
            int bonus = (i == 0) ? bonusEstrategia(estrategia) : 0;
            desempenhos[i] = calcularDesempenho(habilidades[i], bonus);
        }

        int[] chegada = ordenarPosicoes(desempenhos);
        System.out.println("\n--- Resultado da corrida ---");
        for (int pos = 0; pos < chegada.length; pos++) {
            int piloto = chegada[pos];
            pontos[piloto] += PONTOS_POSICAO[pos];
            System.out.println((pos + 1) + "º " + nomes[piloto] + " (desempenho " + desempenhos[piloto]
                    + ") +" + PONTOS_POSICAO[pos] + " pontos");

            if (piloto == 0) {
                saldo += PREMIO_POSICAO[pos];
                System.out.println("   Você ganhou R$ " + PREMIO_POSICAO[pos] + "!");
            }
        }
        corridas++;
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public static void opcaoBuscar() {
        System.out.print("Nome do piloto: ");
        String busca = sc.nextLine().trim();
        int p = buscarPiloto(busca);

        if (p == -1) {
            System.out.println("Piloto não encontrado!");
        } else {
            System.out.println("Piloto: " + nomes[p] + " | Habilidade: " + habilidades[p]
                    + " | Pontos: " + pontos[p]);
        }
    }

    // ===================== MAIN =====================
    public static void main(String[] args) {
        System.out.print("Informe o nome do seu piloto: ");
        nomes[0] = sc.nextLine().trim();

        int opcao;
        do {
            opcao = exibirMenu();

            switch (opcao) {
                case 1:
                    mostrarClassificacao();
                    break;
                case 2:
                    opcaoTreinar();
                    break;
                case 3:
                    opcaoCorrer();
                    break;
                case 4:
                    opcaoBuscar();
                    break;
                case 0:
                    System.out.println("Fim do campeonato!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
