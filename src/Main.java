import java.util.Random;
import java.util.Scanner;
public class Main {

    void main() {

        Scanner sc = new Scanner(System.in);
        int opcao = -1;
        int habilidade = 50;
        int pontos = 0;
        int saldo = 500;
        int corridas = 0;
        int estrategia = 0;
        int desempenho = 0;
        int valorestrategia = 0;
        String piloto = "";
        Random random = new Random();


        System.out.println("Qual o nome do piloto?");
        piloto = sc.nextLine();

        System.out.println("===== JAVA F1 SIMULATOR =====");
        System.out.println("Piloto: " + piloto + " Habilidade: " + habilidade);
        System.out.println("Pontos: " + pontos + " Saldo: R$ " + saldo);


        while (opcao != 0) {


            System.out.println("1 - Visualizar piloto");
            System.out.println("2 - Treinar piloto");
            System.out.println("3 - Participar de corrida");
            System.out.println("4 - Consultar resultados");
            System.out.println("0 - Sair");
            System.out.println("Escolha: ");
            opcao = sc.nextInt();


            switch (opcao) {
                case 0:
                    System.out.println("FINALIZADO");
                    break;

                case 1:
                    System.out.println("Nome: " + piloto);
                    System.out.println("Habilidade:  " + habilidade);
                    System.out.println("Pontução: " + pontos);
                    System.out.println("Dinheiro: " + saldo);
                    System.out.println("Corridas: " + corridas);
                    break;

                case 2:
                    if (habilidade >= 100) {
                        System.out.println("O treinamento falhou. ");
                        break;
                    }

                    if (saldo >= 300) {
                        saldo = saldo - 300;
                        System.out.println("Iniciar treinamento");
                        int sorteio = random.nextInt(10) + 1;

                        if (sorteio >= 6) {
                            System.out.println("O treinamento funcionou !");
                            System.out.println("Habilidade aumentada. ");
                            habilidade += 5;
                        } else {
                            System.out.println("O treinamento falhou. ");
                        }
                    } else {
                        System.out.println("Saldo insuficiente. ");
                    }
                    break;

                case 3:


                    while (estrategia != 1 && estrategia != 2 && estrategia != 3) {
                        System.out.println("1 - Conservadora");
                        System.out.println("2 - Equilibrada");
                        System.out.println("3 - Agressiva");
                        System.out.println("Qual estratégia você escolhe? ");
                        estrategia = sc.nextInt();


                        if (estrategia != 1 && estrategia != 2 && estrategia != 3) {
                            System.out.println("Escolha de novo!");


                        } else {
                            if (estrategia == 2) {
                                valorestrategia += 5;
                            } else if (estrategia == 3) {
                                valorestrategia += 10;
                            }
                        }
                    }
                    int sorte = random.nextInt(11);
                    System.out.println("Sua sorte é: " + sorte);
                    System.out.println("Corrida iniciada! ");


                    desempenho = habilidade + valorestrategia + sorte;

                    if(desempenho >= 90) {
                        System.out.println("Parabéns! Você venceu! ");
                        System.out.println("Saldo + 1000");
                        System.out.println("Pontos + 25");
                        saldo += 1000;
                        pontos += 25;
                    } else if (desempenho>= 75) {
                        System.out.println("Ficou em segundo lugar! ");
                        System.out.println("Saldo + 700");
                        System.out.println("Pontos + 18");
                        saldo += 700;
                        pontos += 18;
                    } else if (desempenho >= 60) {
                        System.out.println("Ficou em terceiro lugar! ");
                        System.out.println("Saldo + 500");
                        System.out.println("Pontos + 15");
                        saldo += 500;
                        pontos += 15;
                    } else {
                        System.out.println("Se cagou! ");
                        System.out.println("Saldo + 300");
                        System.out.println("Pontos + 10");
                        saldo += 300;
                        pontos += 10;
                    }

                    corridas ++;
                    estrategia = 0;
                    valorestrategia = 0;
                    break;

                case 4:
                    System.out.println("Corridas: " + corridas);
                    System.out.println("Pontos: " + pontos);
                    System.out.println("Saldo: " + saldo);
                    break;
            }

        }
    }
}

