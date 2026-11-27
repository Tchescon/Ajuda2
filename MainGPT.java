import java.util.Random;
import java.util.Scanner;

public class MainGPT {

    public static int exibirMenu(Scanner sc) {
        System.out.println("\n===== JAVA F1 SIMULATOR =====");
        System.out.println("1 - Visualizar piloto");
        System.out.println("2 - Treinar piloto");
        System.out.println("3 - Participar de corrida");
        System.out.println("4 - Consultar resultados");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");

        return sc.nextInt();
    }

    public static void mostrarPiloto(String piloto, int habilidade,
                                     int pontos, int saldo, int corridas) {
        System.out.println("\n===== DADOS DO PILOTO =====");
        System.out.println("Nome: " + piloto);
        System.out.println("Habilidade: " + habilidade);
        System.out.println("Pontuação: " + pontos);
        System.out.println("Dinheiro: R$ " + saldo);
        System.out.println("Corridas: " + corridas);
    }

    public static int treinar(int habilidade, int sorteio) {

        if (sorteio >= 6) {
            System.out.println("Treinamento concluído!");
            habilidade += 5;

            if (habilidade > 100) {
                habilidade = 100;
            }

            System.out.println("Habilidade atual: " + habilidade);

        } else {
            System.out.println("Treinamento falhou!");
            System.out.println("Habilidade atual: " + habilidade);
        }

        return habilidade;
    }

    public static int calcularDesempenho(int habilidade, int bonus, int sorte) {
        return habilidade + bonus + sorte;
    }

    public static int calcularPontos(int desempenho) {

        if (desempenho >= 90) {
            return 25;
        } else if (desempenho >= 75) {
            return 18;
        } else if (desempenho >= 60) {
            return 15;
        } else {
            return 10;
        }
    }

    public static int calcularPremio(int desempenho) {

        if (desempenho >= 90) {
            return 1000;
        } else if (desempenho >= 75) {
            return 700;
        } else if (desempenho >= 60) {
            return 500;
        } else {
            return 300;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int opcao = -1;
        int habilidade = 50;
        int pontos = 0;
        int saldo = 500;
        int corridas = 0;

        System.out.print("Qual o nome do piloto? ");
        String piloto = sc.nextLine();

        while (opcao != 0) {

            opcao = exibirMenu(sc);

            switch (opcao) {

                case 0:
                    System.out.println("FINALIZADO!");
                    break;

                case 1:
                    mostrarPiloto(piloto, habilidade, pontos, saldo, corridas);
                    break;

                case 2:

                    if (habilidade >= 100) {
                        System.out.println("Habilidade máxima atingida!");
                        break;
                    }

                    if (saldo >= 300) {

                        saldo -= 300;

                        int sorteio = random.nextInt(10) + 1;

                        habilidade = treinar(habilidade, sorteio);

                    } else {
                        System.out.println("Saldo insuficiente!");
                    }

                    break;

                case 3:

                    int estrategia = 0;
                    int bonus = 0;

                    while (estrategia != 1 && estrategia != 2 && estrategia != 3) {

                        System.out.println("1 - Conservadora");
                        System.out.println("2 - Equilibrada");
                        System.out.println("3 - Agressiva");
                        System.out.print("Qual estratégia você escolhe? ");

                        estrategia = sc.nextInt();

                        if (estrategia == 1) {
                            bonus = 0;
                        } else if (estrategia == 2) {
                            bonus = 5;
                        } else if (estrategia == 3) {
                            bonus = 10;
                        } else {
                            System.out.println("Escolha inválida!");
                        }
                    }

                    int sorte = random.nextInt(11);

                    int desempenho = calcularDesempenho(habilidade, bonus, sorte);

                    System.out.println("Sua sorte: " + sorte);
                    System.out.println("Desempenho: " + desempenho);

                    int pontosGanhos = calcularPontos(desempenho);
                    int premio = calcularPremio(desempenho);

                    if (desempenho >= 90) {
                        System.out.println("1º lugar!");
                    } else if (desempenho >= 75) {
                        System.out.println("2º lugar!");
                    } else if (desempenho >= 60) {
                        System.out.println("3º lugar!");
                    } else {
                        System.out.println("5º lugar!");
                    }

                    System.out.println("Pontos ganhos: " + pontosGanhos);
                    System.out.println("Prêmio: R$ " + premio);

                    pontos += pontosGanhos;
                    saldo += premio;
                    corridas++;

                    break;

                case 4:
                    System.out.println("\n===== RESULTADOS =====");
                    System.out.println("Corridas: " + corridas);
                    System.out.println("Pontos: " + pontos);
                    System.out.println("Saldo: R$ " + saldo);
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        sc.close();
    }
}