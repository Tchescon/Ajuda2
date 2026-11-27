package provas;

import java.util.Random;
import java.util.Scanner;

/*
 * EXERCÍCIO 8 - BATALHA RPG POR TURNOS (laço dentro de laço)
 *
 * O herói começa com vida 100 (máxima 100), ataque 20, defesa 5, 3 poções, R$ 100 e 0 vitórias.
 *
 * 1 - Ver herói
 * 2 - Lutar : surge um monstro (vida = 40 + sorteio de 0 a 29 + 5 x vitórias;
 *             ataque = 8 + sorteio de 0 a 7 + vitórias). A luta tem turnos (laço) até alguém morrer
 *             ou o herói fugir. A cada turno o herói escolhe:
 *             1 - Atacar  : dano = ataque + dado D6 (1 a 6). Dado D20 igual a 20 = crítico (dano x2).
 *             2 - Defender: neste turno o dano recebido cai pela metade.
 *             3 - Poção   : recupera 40 de vida (até a máxima). Gasta 1 poção.
 *             4 - Fugir   : sorteio 1 a 10; 6 ou mais foge com sucesso. Se falhar, o monstro ataca.
 *             Dano do monstro no herói = ataque do monstro - defesa do herói (mínimo 1).
 *             Vitória: ganha R$ 30 a R$ 60 e +1 vitória. Derrota: fim de jogo.
 * 3 - Loja  : 1 - Poção (R$ 50) | 2 - Afiar arma, ataque +5 (R$ 100). Cobrar do dinheiro.
 * 4 - Descansar : custa R$ 30 e recupera toda a vida. Não permitir com vida cheia ou sem dinheiro.
 * 0 - Sair
 */
public class Ex8_BatalhaRPG {

    static final Scanner sc = new Scanner(System.in);
    static final Random random = new Random();

    static final int VIDA_MAXIMA = 100;
    static final int PRECO_POCAO = 50;
    static final int PRECO_ARMA = 100;
    static final int CUSTO_DESCANSO = 30;

    static String nome;
    static int vida = VIDA_MAXIMA;
    static int ataque = 20;
    static int defesa = 5;
    static int pocoes = 3;
    static int dinheiro = 100;
    static int vitorias = 0;
    static boolean jogoAtivo = true;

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
        System.out.println("\n========== BATALHA RPG ==========");
        System.out.println("Herói: " + nome + " | Vida: " + vida + "/" + VIDA_MAXIMA);
        System.out.println("Dinheiro: R$ " + dinheiro + " | Vitórias: " + vitorias);
        System.out.println("1 - Ver herói");
        System.out.println("2 - Lutar");
        System.out.println("3 - Loja");
        System.out.println("4 - Descansar");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
        return lerInteiro();
    }

    public static void mostrarHeroi() {
        System.out.println("\n--- Herói ---");
        System.out.println("Nome: " + nome);
        System.out.println("Vida: " + vida + "/" + VIDA_MAXIMA);
        System.out.println("Ataque: " + ataque);
        System.out.println("Defesa: " + defesa);
        System.out.println("Poções: " + pocoes);
        System.out.println("Dinheiro: R$ " + dinheiro);
        System.out.println("Vitórias: " + vitorias);
    }

    public static int calcularDanoHeroi(int ataque, int dadoD6, int dadoD20) {
        int dano = ataque + dadoD6;
        if (dadoD20 == 20) {
            System.out.println("CRÍTICO!");
            dano *= 2;
        }
        return dano;
    }

    public static int calcularDanoMonstro(int ataqueMonstro, int defesa, boolean defendendo) {
        int dano = Math.max(1, ataqueMonstro - defesa);
        if (defendendo) {
            dano = Math.max(1, dano / 2);
        }
        return dano;
    }

    // Retorna a vida depois de usar a poção
    public static int usarPocao(int vida) {
        return Math.min(VIDA_MAXIMA, vida + 40);
    }

    // ===================== COMBATE =====================
    public static void lutar() {
        int vidaMonstro = 40 + random.nextInt(30) + 5 * vitorias;
        int ataqueMonstro = 8 + random.nextInt(8) + vitorias;
        boolean fugiu = false;

        System.out.println("\nUm monstro apareceu! Vida: " + vidaMonstro + " | Ataque: " + ataqueMonstro);

        while (vidaMonstro > 0 && vida > 0 && !fugiu) {
            System.out.println("\nSua vida: " + vida + " | Vida do monstro: " + vidaMonstro);
            System.out.println("1 - Atacar | 2 - Defender | 3 - Poção (" + pocoes + ") | 4 - Fugir");
            System.out.print("Ação: ");
            int acao = lerInteiro();

            boolean defendendo = false;
            boolean monstroAtaca = true;

            if (acao == 1) {
                int dano = calcularDanoHeroi(ataque, random.nextInt(6) + 1, random.nextInt(20) + 1);
                vidaMonstro -= dano;
                System.out.println("Você causou " + dano + " de dano!");
            } else if (acao == 2) {
                defendendo = true;
                System.out.println("Você se defende!");
            } else if (acao == 3) {
                if (pocoes <= 0) {
                    System.out.println("Você não tem poções!");
                    continue;
                }
                pocoes--;
                vida = usarPocao(vida);
                System.out.println("Você usou uma poção! Vida: " + vida);
            } else if (acao == 4) {
                int sorteio = random.nextInt(10) + 1;
                if (sorteio >= 6) {
                    System.out.println("Você fugiu! (sorteio " + sorteio + ")");
                    fugiu = true;
                    monstroAtaca = false;
                } else {
                    System.out.println("Não conseguiu fugir! (sorteio " + sorteio + ")");
                }
            } else {
                System.out.println("Ação inválida!");
                continue;
            }

            if (vidaMonstro > 0 && monstroAtaca) {
                int danoMonstro = calcularDanoMonstro(ataqueMonstro, defesa, defendendo);
                vida -= danoMonstro;
                System.out.println("O monstro causou " + danoMonstro + " de dano em você!");
            }
        }

        if (fugiu) {
            return;
        }
        if (vida <= 0) {
            vida = 0;
            jogoAtivo = false;
        } else {
            int recompensa = 30 + random.nextInt(31);
            dinheiro += recompensa;
            vitorias++;
            System.out.println("\nVitória! +R$ " + recompensa + " | Vitórias: " + vitorias);
        }
    }

    // ===================== OUTRAS OPÇÕES =====================
    public static void opcaoLoja() {
        System.out.println("\n--- Loja ---");
        System.out.println("1 - Poção (R$ " + PRECO_POCAO + ")");
        System.out.println("2 - Afiar arma, ataque +5 (R$ " + PRECO_ARMA + ")");
        System.out.print("Escolha: ");
        int item = lerInteiro();

        if (item == 1) {
            if (dinheiro < PRECO_POCAO) {
                System.out.println("Dinheiro insuficiente!");
                return;
            }
            dinheiro -= PRECO_POCAO;
            pocoes++;
            System.out.println("Poção comprada! Poções: " + pocoes);
        } else if (item == 2) {
            if (dinheiro < PRECO_ARMA) {
                System.out.println("Dinheiro insuficiente!");
                return;
            }
            dinheiro -= PRECO_ARMA;
            ataque += 5;
            System.out.println("Arma afiada! Ataque: " + ataque);
        } else {
            System.out.println("Item inválido!");
        }
    }

    public static void opcaoDescansar() {
        if (vida >= VIDA_MAXIMA) {
            System.out.println("Sua vida já está cheia!");
            return;
        }
        if (dinheiro < CUSTO_DESCANSO) {
            System.out.println("Dinheiro insuficiente! Descansar custa R$ " + CUSTO_DESCANSO + ".");
            return;
        }
        dinheiro -= CUSTO_DESCANSO;
        vida = VIDA_MAXIMA;
        System.out.println("Você descansou e recuperou toda a vida!");
    }

    // ===================== MAIN =====================
    public static void main(String[] args) {
        System.out.print("Informe o nome do herói: ");
        nome = sc.nextLine().trim();

        int opcao;
        do {
            opcao = exibirMenu();

            switch (opcao) {
                case 1:
                    mostrarHeroi();
                    break;
                case 2:
                    lutar();
                    break;
                case 3:
                    opcaoLoja();
                    break;
                case 4:
                    opcaoDescansar();
                    break;
                case 0:
                    System.out.println("Até a próxima aventura!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0 && jogoAtivo);

        if (!jogoAtivo) {
            System.out.println("\n===== GAME OVER =====");
            System.out.println(nome + " caiu em batalha com " + vitorias + " vitórias.");
        }
    }
}
