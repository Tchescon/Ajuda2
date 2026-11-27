package provas;

import java.util.Random;
import java.util.Scanner;

/*
 * EXERCÍCIO 1 - PET VIRTUAL
 *
 * Você controla um único pet. Ele começa com fome 50, energia 50, felicidade 50,
 * R$ 200 e 0 dias vividos. (Fome, energia e felicidade vão de 0 a 100.)
 *
 * 1 - Ver pet
 * 2 - Alimentar : custa R$ 50 (cobrado ANTES). Sorteio de 1 a 10:
 *                 4 ou mais -> fome diminui 30. Caso contrário a comida estraga: fome aumenta 10.
 *                 Não permitir sem saldo ou com fome igual a 0.
 * 3 - Brincar   : gasta 20 de energia (precisa ter pelo menos 20). Sorteio de 1 a 10:
 *                 6 ou mais -> felicidade +20. Caso contrário o pet se machuca: felicidade -10.
 * 4 - Dormir    : passa 1 dia. Energia +40, fome +20. Calcula o bem-estar:
 *                 bemEstar = felicidade + energia - fome
 *                 100 ou mais -> 30 pontos e R$ 150
 *                 60 a 99     -> 20 pontos e R$ 100
 *                 abaixo de 60-> 10 pontos e R$ 50
 * 5 - Consultar : dias, pontos, moedas e pontos dos últimos 5 dias (vetor).
 * 0 - Sair
 */
public class Ex1_PetVirtual {

    static final Scanner sc = new Scanner(System.in);
    static final Random random = new Random();

    static final int CUSTO_COMIDA = 50;
    static final int GASTO_BRINCAR = 20;
    static final int TAMANHO_HISTORICO = 5;

    static String nomePet;
    static int fome = 50;
    static int energia = 50;
    static int felicidade = 50;
    static int moedas = 200;
    static int dias = 0;
    static int pontos = 0;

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
        System.out.println("\n========== PET VIRTUAL ==========");
        System.out.println("Pet: " + nomePet + " | Dias: " + dias);
        System.out.println("Moedas: R$ " + moedas + " | Pontos: " + pontos);
        System.out.println("1 - Ver pet");
        System.out.println("2 - Alimentar");
        System.out.println("3 - Brincar");
        System.out.println("4 - Dormir");
        System.out.println("5 - Consultar resultados");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
        return lerInteiro();
    }

    public static void mostrarPet(String nome, int fome, int energia, int felicidade, int moedas, int dias) {
        System.out.println("\n--- Pet ---");
        System.out.println("Nome: " + nome);
        System.out.println("Fome: " + fome);
        System.out.println("Energia: " + energia);
        System.out.println("Felicidade: " + felicidade);
        System.out.println("Moedas: R$ " + moedas);
        System.out.println("Dias vividos: " + dias);
    }

    // Mantém o valor entre 0 e 100
    public static int limitar(int valor) {
        return Math.max(0, Math.min(100, valor));
    }

    // Retorna a fome depois da refeição
    public static int alimentar(int fome, int sorteio) {
        if (sorteio >= 4) {
            return limitar(fome - 30);
        }
        return limitar(fome + 10);
    }

    // Retorna a felicidade depois da brincadeira
    public static int brincar(int felicidade, int sorteio) {
        if (sorteio >= 6) {
            return limitar(felicidade + 20);
        }
        return limitar(felicidade - 10);
    }

    public static int calcularBemEstar(int fome, int energia, int felicidade) {
        return felicidade + energia - fome;
    }

    public static int calcularPontos(int bemEstar) {
        if (bemEstar >= 100) return 30;
        if (bemEstar >= 60) return 20;
        return 10;
    }

    public static int calcularPremio(int bemEstar) {
        if (bemEstar >= 100) return 150;
        if (bemEstar >= 60) return 100;
        return 50;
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
    public static void opcaoAlimentar() {
        if (fome == 0) {
            System.out.println("O pet está sem fome!");
            return;
        }
        if (moedas < CUSTO_COMIDA) {
            System.out.println("Moedas insuficientes! Comida custa R$ " + CUSTO_COMIDA + ".");
            return;
        }

        moedas -= CUSTO_COMIDA; // cobrado antes do resultado
        int sorteio = random.nextInt(10) + 1;
        System.out.println("Comida custa R$ " + CUSTO_COMIDA + ". Sorteio: " + sorteio);

        int novaFome = alimentar(fome, sorteio);
        if (novaFome < fome) {
            System.out.println("O pet comeu bem! Fome: " + novaFome);
        } else {
            System.out.println("A comida estragou! Fome: " + novaFome);
        }
        fome = novaFome;
        System.out.println("Moedas atuais: R$ " + moedas);
    }

    public static void opcaoBrincar() {
        if (energia < GASTO_BRINCAR) {
            System.out.println("O pet está cansado demais para brincar!");
            return;
        }

        energia -= GASTO_BRINCAR;
        int sorteio = random.nextInt(10) + 1;
        System.out.println("Sorteio: " + sorteio);

        int novaFelicidade = brincar(felicidade, sorteio);
        if (novaFelicidade > felicidade) {
            System.out.println("Que divertido! Felicidade: " + novaFelicidade);
        } else {
            System.out.println("O pet se machucou! Felicidade: " + novaFelicidade);
        }
        felicidade = novaFelicidade;
    }

    public static void opcaoDormir() {
        dias++;
        energia = limitar(energia + 40);
        fome = limitar(fome + 20);

        int bemEstar = calcularBemEstar(fome, energia, felicidade);
        int pontosDia = calcularPontos(bemEstar);
        int premio = calcularPremio(bemEstar);

        pontos += pontosDia;
        moedas += premio;
        registrarHistorico(pontosDia);

        System.out.println("O pet dormiu. Dia " + dias + " concluído!");
        System.out.println("Bem-estar: " + bemEstar + " | +" + pontosDia + " pontos | +R$ " + premio);
    }

    public static void opcaoResultados() {
        System.out.println("\n--- Resultados ---");
        System.out.println("Dias vividos: " + dias);
        System.out.println("Pontos acumulados: " + pontos);
        System.out.println("Moedas atuais: R$ " + moedas);
        System.out.println("Pontos dos últimos dias:");
        if (qtdHistorico == 0) {
            System.out.println("Nenhum dia concluído ainda.");
        } else {
            for (int i = 0; i < qtdHistorico; i++) {
                System.out.println("  Registro " + (i + 1) + ": " + historico[i] + " pontos");
            }
        }
    }

    // ===================== MAIN =====================
    public static void main(String[] args) {
        System.out.print("Informe o nome do pet: ");
        nomePet = sc.nextLine().trim();

        int opcao;
        do {
            opcao = exibirMenu();

            switch (opcao) {
                case 1:
                    mostrarPet(nomePet, fome, energia, felicidade, moedas, dias);
                    break;
                case 2:
                    opcaoAlimentar();
                    break;
                case 3:
                    opcaoBrincar();
                    break;
                case 4:
                    opcaoDormir();
                    break;
                case 5:
                    opcaoResultados();
                    break;
                case 0:
                    System.out.println("Até a próxima, " + nomePet + " vai sentir saudade!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
