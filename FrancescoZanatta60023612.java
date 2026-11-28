import javax.sound.midi.spi.SoundbankReader;
import java.util.Random;
import java.util.Scanner;
public class FrancescoZanatta60023612 {

    public static int exibirMenu(Scanner sc) {
        int opcao = -1;
        do {
            System.out.println("1 - Consultar situação");
            System.out.println("2 - Abastecer Moto");
            System.out.println("3 - Realizar entrega");
            System.out.println("4 - Consultar ganhos");
            System.out.println("0 - Sair");
            System.out.println("Escolha: ");
            opcao = sc.nextInt();
        }while (opcao > 4 || opcao < 0);

        return opcao;
    }
    public static void mostrarSituacao( int saldo, int combustivelatual, int tentativasentrega, int entregasconcluidas) {
        System.out.println("Saldo: " + saldo);
        System.out.println("Combustível restante: " + combustivelatual);
        System.out.println("Tentativas de Entrega: " + tentativasentrega);
        System.out.println("Entregas concluídas: " + entregasconcluidas);

    }
    public static int calcularCusto(int precolitros, int litros, int saldo) {
        precolitros = litros * 6;
        System.out.println("A conta ficou em " + precolitros);
        saldo = saldo - precolitros;

        return saldo;
    }
    public static int resultado(Random random) {
        int sorte = random.nextInt(10) + 1;

        return sorte;
    }
    public static void mostrarGanhos(int tentativasentrega, int entregasconcluidas, int totalentregas, int saldo) {
        System.out.println("Tentativas realizadas: " + tentativasentrega);
        System.out.println("Entregas concluídas: " + entregasconcluidas);
        System.out.println("Total recebido: " + totalentregas);
        System.out.println("Saldo atual: " + saldo);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Random random = new Random();
        int saldo = 100;
        int opcao = -1;
        int tentativasentrega = 0;
        int entregasconcluidas = 0;
        int limitetanque = 20;
        int combustivelatual = 10;
        int combustivelparcial = combustivelatual;
        int precolitros = 0;
        int litros = 0;
        int entrega = 0;
        int combustivelconsumido = 0;
        int valorprevisto = 0;
        int totalentregas = 0;


        while (opcao != 0) {

            opcao = exibirMenu(sc);

            switch (opcao) {
                case 0:
                    System.out.println("FINALIZADO");
                    break;

                case 1:

                    mostrarSituacao(saldo, combustivelatual, tentativasentrega, entregasconcluidas);
                    break;

                case 2:
                    System.out.println("Quantos litros você quer abastecer? ");
                    litros = sc.nextInt();


                    if (litros < 1) {
                        System.out.println("Não pode abastecer! ");
                    }
                    if (litros > limitetanque) {
                        System.out.println("Não pode abastecer!");
                    }
                    if (saldo < litros * 6) {
                        System.out.println("Não pode abastecer!");
                    }


                    combustivelparcial = combustivelparcial + litros;

                    if (combustivelparcial > limitetanque) {
                        System.out.println("Não pode abastecer!");
                        break;

                    } else {
                        combustivelatual = combustivelatual + litros;
                        if (litros >= 1 && litros < combustivelatual) {


                            if (combustivelatual > limitetanque) {
                                System.out.println("Não pode abastecer!");
                            } else {
                            calcularCusto(precolitros,litros,saldo );


                                System.out.println("Litros atuais: " + combustivelatual);
                            }

                        }
                    }
                    break;

                case 3:
                    System.out.println("Qual tipo de entrega? ");
                    System.out.println("1- Curta");
                    System.out.println("2- Média");
                    System.out.println("3- Longa");
                    entrega = sc.nextInt();

                    if (entrega > 3 || entrega < 1) {
                        System.out.println("Opção inválida ");
                    }

                    if (entrega == 1) {
                        valorprevisto = 15;
                        combustivelconsumido = 2;

                        if (combustivelconsumido > combustivelatual) {
                            System.out.println("Combustivel insuficiente! ");
                        } else {
                            int sorte = resultado(random);

                            if (sorte == 10) {
                                System.out.println("Se lascou, furou o pneu! Não recebe.");
                                combustivelconsumido = combustivelconsumido / 2;
                                combustivelatual = combustivelatual - combustivelconsumido;
                                tentativasentrega++;
                            } else if (sorte == 9) {
                                System.out.println("Cliente ausente! Não recebe. ");
                                combustivelatual = combustivelatual - combustivelconsumido;
                                tentativasentrega++;
                            } else if (sorte >= 6) {
                                System.out.println("Você atrasou a entrega! 50% do valor.");
                                combustivelatual = combustivelatual - combustivelconsumido;
                                valorprevisto = valorprevisto / 2;
                                saldo = saldo + valorprevisto;
                                totalentregas = totalentregas + valorprevisto;
                                tentativasentrega++;
                                entregasconcluidas++;
                            } else {
                                System.out.println("Sucesso! 100% do valor.");
                                combustivelatual = combustivelatual - combustivelconsumido;
                                saldo = saldo + valorprevisto;
                                totalentregas = totalentregas + valorprevisto;
                                tentativasentrega++;
                                entregasconcluidas++;
                            }
                        }
                    } else if (entrega == 2) {
                        valorprevisto = 30;
                        combustivelconsumido = 4;

                        if (combustivelconsumido > combustivelatual) {
                            System.out.println("Combustivel insuficiente! ");
                        } else {
                            int sorte = resultado(random);

                            if (sorte == 10) {
                                System.out.println("Se lascou, furou o pneu! Não recebe.");
                                combustivelconsumido = combustivelconsumido / 2;
                                combustivelatual = combustivelatual - combustivelconsumido;
                                tentativasentrega++;
                            } else if (sorte == 9) {
                                System.out.println("Cliente ausente! Não recebe. ");
                                combustivelatual = combustivelatual - combustivelconsumido;
                                tentativasentrega++;
                            } else if (sorte >= 6) {
                                System.out.println("Você atrasou a entrega! 50% do valor.");
                                combustivelatual = combustivelatual - combustivelconsumido;
                                valorprevisto = valorprevisto / 2;
                                saldo = saldo + valorprevisto;
                                totalentregas = totalentregas + valorprevisto;
                                tentativasentrega++;
                                entregasconcluidas++;
                            } else {
                                System.out.println("Sucesso! 100% do valor.");
                                combustivelatual = combustivelatual - combustivelconsumido;
                                saldo = saldo + valorprevisto;
                                totalentregas = totalentregas + valorprevisto;
                                tentativasentrega++;
                                entregasconcluidas++;
                            }


                        }

                    } else if (entrega == 3) {
                        valorprevisto = 50;
                        combustivelconsumido = 6;

                        if (combustivelconsumido > combustivelatual) {
                            System.out.println("Combustivel insuficiente! ");
                        } else {
                            int sorte = resultado(random);

                            if (sorte == 10) {
                                System.out.println("Se lascou, furou o pneu! Não recebe.");
                                combustivelconsumido = combustivelconsumido / 2;
                                combustivelatual = combustivelatual - combustivelconsumido;
                                tentativasentrega++;
                            } else if (sorte == 9) {
                                System.out.println("Cliente ausente! Não recebe. ");
                                combustivelatual = combustivelatual - combustivelconsumido;
                                tentativasentrega++;
                            } else if (sorte >= 6) {
                                System.out.println("Você atrasou a entrega! 50% do valor.");
                                combustivelatual = combustivelatual - combustivelconsumido;
                                valorprevisto = valorprevisto / 2;
                                saldo = saldo + valorprevisto;
                                totalentregas = totalentregas + valorprevisto;
                                tentativasentrega++;
                                entregasconcluidas++;
                            } else {
                                System.out.println("Sucesso! 100% do valor.");
                                combustivelatual = combustivelatual - combustivelconsumido;
                                saldo = saldo + valorprevisto;
                                totalentregas = totalentregas + valorprevisto;
                                tentativasentrega++;
                                entregasconcluidas++;
                            }
                        }
                    }
                                break;
                case 4:
                mostrarGanhos(tentativasentrega, entregasconcluidas, totalentregas, saldo);
            }
        }
    }
}

