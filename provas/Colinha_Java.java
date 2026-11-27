package provas;

import java.util.Random;
import java.util.Scanner;

/*
 * ==========================================================================
 *  COLINHA DE JAVA PARA A PROVA  (estilo "Java F1 Simulator")
 *  Este arquivo compila e roda: rode e veja a saída de cada exemplo.
 * ==========================================================================
 *
 *  ÍNDICE
 *   1. Estrutura básica de um programa
 *   2. Tipos de dados e variáveis
 *   3. Operadores
 *   4. Saída na tela (print)
 *   5. Entrada de dados (Scanner)
 *   6. Números aleatórios (Random)
 *   7. Condicionais: if / else if / else / ternário
 *   8. switch
 *   9. Repetição: while / do-while / for / for-each
 *  10. Métodos (void, retorno, parâmetros)
 *  11. Vetores (arrays) e histórico das últimas 5
 *  12. String
 *  13. Math
 *  14. Variáveis static, constantes e escopo
 *  15. try / catch (entrada inválida)
 *  16. RECEITAS DE PROVA (padrões que mais caem)
 *  17. Erros comuns
 */
public class Colinha_Java {

    // ======================================================================
    // 14. VARIÁVEIS static E CONSTANTES (ficam fora dos métodos)
    // ======================================================================
    // "static"  -> pertence à classe, qualquer método static enxerga.
    // "final"   -> constante: o valor não pode mudar. Por padrão usa MAIÚSCULAS.
    static final int CUSTO_TREINO = 300;
    static final int TAMANHO_HISTORICO = 5;

    static int saldo = 500;          // estado do jogo (muda durante a execução)
    static String nome = "Gabriel";

    // Scanner e Random: crie UM de cada e use no programa todo
    static final Scanner sc = new Scanner(System.in);
    static final Random random = new Random();

    // ======================================================================
    // 1. ESTRUTURA BÁSICA
    // ======================================================================
    // public class Nome  -> o nome da classe deve ser igual ao nome do arquivo (.java)
    // main               -> ponto de entrada: o programa começa aqui
    // import             -> traz classes prontas do Java (Scanner, Random...)
    //
    //   public static void main(String[] args) {
    //       // seu código
    //   }

    // ======================================================================
    // 2. TIPOS DE DADOS E VARIÁVEIS
    // ======================================================================
    static void exemploTipos() {
        int idade = 20;                 // inteiro (sem vírgula)
        double altura = 1.75;           // decimal (com ponto)
        boolean ativo = true;           // verdadeiro ou falso
        char letra = 'A';               // UM caractere (aspas simples)
        String texto = "Olá";           // texto (aspas duplas) - começa com S maiúsculo!

        // Conversão (cast): de decimal para inteiro CORTA a parte decimal
        int cortado = (int) 9.99;       // 9
        double dividido = 10 / 4;       // 2.0  (divisão de inteiros dá inteiro!)
        double certo = 10 / 4.0;        // 2.5

        System.out.println(idade + " " + altura + " " + ativo + " " + letra + " " + texto);
        System.out.println(cortado + " " + dividido + " " + certo);
    }

    // ======================================================================
    // 3. OPERADORES
    // ======================================================================
    static void exemploOperadores() {
        int a = 10, b = 3;
        System.out.println(a + b);   // 13  soma
        System.out.println(a - b);   // 7   subtração
        System.out.println(a * b);   // 30  multiplicação
        System.out.println(a / b);   // 3   divisão inteira
        System.out.println(a % b);   // 1   resto da divisão (módulo)

        // Atalhos
        int x = 5;
        x += 3;   // x = x + 3  -> 8
        x -= 2;   // x = x - 2  -> 6
        x++;      // x = x + 1  -> 7
        x--;      // x = x - 1  -> 6

        // Comparação (resultado é true ou false)
        // ==  igual   !=  diferente   >  maior   <  menor   >=  maior ou igual   <=  menor ou igual
        // Lógicos:  &&  E (os dois)    ||  OU (um dos dois)    !  NÃO (inverte)
        boolean passou = (x >= 6) && (x < 10);
        System.out.println(passou);
    }

    // ======================================================================
    // 4. SAÍDA NA TELA
    // ======================================================================
    static void exemploSaida() {
        System.out.println("Com quebra de linha");    // println = print + enter
        System.out.print("Sem quebra de linha ");     // print
        System.out.println("Saldo: R$ " + saldo);     // + junta texto e variável
        System.out.println("\nTexto com linha em branco antes (\\n = nova linha)");
        System.out.printf("Formatado: %d reais, %.2f metros, %s%n", 300, 1.756, "ok");
        // %d inteiro | %.2f decimal com 2 casas | %s texto | %n quebra de linha
    }

    // ======================================================================
    // 5. ENTRADA DE DADOS (Scanner)
    // ======================================================================
    //   Scanner sc = new Scanner(System.in);
    //   int n = sc.nextInt();        // lê um inteiro
    //   double d = sc.nextDouble();  // lê um decimal
    //   String palavra = sc.next();  // lê UMA palavra (para no espaço)
    //   String linha = sc.nextLine();// lê a linha inteira (com espaços)
    //
    // PEGADINHA: depois de nextInt(), sobra um "enter" no teclado e o próximo
    // nextLine() lê vazio. SOLUÇÃO: ler SEMPRE com nextLine() e converter,
    // como no método abaixo (igual ao do F1).
    static int lerInteiro() {
        try {
            return Integer.parseInt(sc.nextLine().trim());   // texto -> int
        } catch (NumberFormatException e) {                   // se não for número...
            return -1;                                        // ...devolve -1 (opção inválida)
        }
    }

    // ======================================================================
    // 6. NÚMEROS ALEATÓRIOS (Random)
    // ======================================================================
    //   random.nextInt(N)        -> sorteia de 0 até N-1
    //   random.nextInt(N) + 1    -> sorteia de 1 até N
    //   random.nextInt(11)       -> de 0 a 10
    //   random.nextInt(B-A+1)+A  -> de A até B   (ex.: 40 a 90 -> nextInt(51) + 40)
    static void exemploRandom() {
        int dado = random.nextInt(6) + 1;          // 1 a 6
        int sorte = random.nextInt(11);            // 0 a 10
        int adversario = random.nextInt(51) + 40;  // 40 a 90
        System.out.println(dado + " " + sorte + " " + adversario);
    }

    // ======================================================================
    // 7. CONDICIONAIS
    // ======================================================================
    static void exemploIf(int nota) {
        // if      -> "se" a condição for verdadeira, faz isto
        // else if -> "senão, se" esta outra condição for verdadeira
        // else    -> "senão": nenhuma anterior foi verdadeira
        // Só UM bloco executa (o primeiro verdadeiro). A ORDEM IMPORTA!
        if (nota >= 90) {
            System.out.println("Excelente");
        } else if (nota >= 60) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }

        // Ternário: condição ? valorSeVerdadeiro : valorSeFalso
        String situacao = (nota >= 60) ? "Passou" : "Não passou";
        System.out.println(situacao);

        // Comparar String: use equals (NUNCA ==)
        // if (texto.equals("sim")) { ... }   | equalsIgnoreCase ignora maiúsculas
    }

    // ======================================================================
    // 8. SWITCH (menu)
    // ======================================================================
    static void exemploSwitch(int opcao) {
        // switch compara UMA variável com vários valores fixos.
        // break  -> sai do switch (sem ele, "cai" no próximo case!)
        // default-> roda se nenhum case bateu (opção inválida)
        switch (opcao) {
            case 1:
                System.out.println("Visualizar");
                break;
            case 2:
                System.out.println("Treinar");
                break;
            case 0:
                System.out.println("Sair");
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    // ======================================================================
    // 9. REPETIÇÃO
    // ======================================================================
    static void exemploLacos() {
        // while: repete ENQUANTO a condição for verdadeira (testa antes; pode não rodar nenhuma vez)
        int i = 1;
        while (i <= 3) {
            System.out.println("while " + i);
            i++;                       // não esqueça de mudar a variável, senão loop infinito!
        }

        // do-while: roda PELO MENOS UMA VEZ e testa no fim (ideal para MENU)
        int opcao;
        int tentativas = 0;
        do {
            opcao = tentativas;        // aqui seria: opcao = exibirMenu();
            tentativas++;
        } while (opcao != 2);          // repete até a opção ser 2 (sair)
        System.out.println("do-while terminou");

        // for (inicio; condição; passo): quando se sabe quantas vezes repetir
        for (int j = 0; j < 3; j++) {
            System.out.println("for " + j);   // 0, 1, 2
        }

        // for-each: percorre todos os elementos de um vetor
        int[] numeros = {10, 20, 30};
        for (int n : numeros) {
            System.out.println("elemento " + n);
        }

        // break    -> sai do laço na hora
        // continue -> pula para a próxima volta
        for (int k = 0; k < 5; k++) {
            if (k == 1) continue;      // pula o 1
            if (k == 3) break;         // para no 3
            System.out.println("k = " + k);   // 0, 2
        }
    }

    // ======================================================================
    // 10. MÉTODOS
    // ======================================================================
    // Forma:  public static TIPO_DE_RETORNO nome(TIPO parametro, ...) { ... }
    // void    -> não devolve nada (só executa)
    // int/String/boolean... -> DEVOLVE um valor com "return"
    // parâmetros -> informações que o método recebe para trabalhar

    static void saudacao(String nomePiloto) {          // void + 1 parâmetro
        System.out.println("Olá, " + nomePiloto + "!");
    }

    static int somar(int a, int b) {                   // retorna int
        return a + b;
    }

    // Padrão da prova: devolve o novo valor depois de uma tentativa
    static int treinar(int habilidade, int sorteio) {
        if (sorteio >= 6) {
            return Math.min(100, habilidade + 5);      // sucesso (nunca passa de 100)
        }
        return habilidade;                             // falhou: continua igual
    }

    // Padrão da prova: tabela de faixas -> sempre do MAIOR para o MENOR
    static int calcularPontos(int desempenho) {
        if (desempenho >= 90) return 25;
        if (desempenho >= 75) return 18;
        if (desempenho >= 60) return 15;
        return 10;                                     // "abaixo de 60"
    }

    // O return encerra o método na hora; por isso if sem else funciona acima.

    // ======================================================================
    // 11. VETORES (ARRAYS)
    // ======================================================================
    static void exemploVetor() {
        int[] pontos = new int[5];          // 5 posições, começam com 0 (índices 0 a 4)
        pontos[0] = 25;                     // escreve na posição 0
        System.out.println(pontos[0]);      // lê a posição 0
        System.out.println(pontos.length);  // tamanho = 5 (sem parênteses!)

        String[] nomes = {"Ana", "Bia", "Caio"};   // já cria com valores
        for (int i = 0; i < nomes.length; i++) {
            System.out.println(i + " - " + nomes[i]);
        }

        // Vetores PARALELOS: mesma posição = mesmo item
        String[] produtos = {"X-Burger", "Refri"};
        int[] precos = {20, 8};
        System.out.println(produtos[1] + " custa " + precos[1]);

        // Achar o MENOR valor (guarda a POSIÇÃO)
        int[] estoque = {10, 3, 7};
        int posMenor = 0;
        for (int i = 1; i < estoque.length; i++) {
            if (estoque[i] < estoque[posMenor]) {
                posMenor = i;
            }
        }
        System.out.println("Menor estoque na posição " + posMenor);
    }

    // HISTÓRICO DAS ÚLTIMAS 5 (desafio extra do F1): não ultrapassa a capacidade
    static int[] historico = new int[TAMANHO_HISTORICO];
    static int qtdHistorico = 0;

    static void registrarHistorico(int valor) {
        if (qtdHistorico == TAMANHO_HISTORICO) {            // cheio?
            for (int i = 1; i < TAMANHO_HISTORICO; i++) {   // desloca tudo 1 posição para trás
                historico[i - 1] = historico[i];
            }
            historico[TAMANHO_HISTORICO - 1] = valor;       // novo vai no fim
        } else {
            historico[qtdHistorico] = valor;                // ainda tem espaço
            qtdHistorico++;
        }
    }

    // ======================================================================
    // 12. STRING
    // ======================================================================
    static void exemploString() {
        String s = "  Java F1  ";
        System.out.println(s.length());              // 11  quantidade de caracteres
        System.out.println(s.trim());                // "Java F1"  tira espaços das pontas
        System.out.println(s.toUpperCase());         // MAIÚSCULAS
        System.out.println(s.toLowerCase());         // minúsculas
        System.out.println(s.trim().charAt(0));      // 'J'  caractere na posição 0
        System.out.println(s.contains("F1"));        // true
        System.out.println(s.trim().equals("Java F1"));   // true (comparar texto)
        System.out.println(s.trim().substring(0, 4));     // "Java" (do 0 até antes do 4)
        System.out.println(s.isEmpty());             // false  (true se for "")
        int n = Integer.parseInt("42");              // texto -> int
        String t = String.valueOf(42);               // int -> texto
        System.out.println(n + t);                   // 4242 ? (84 + "42" não: 42 + "42" = "4242")
    }

    // ======================================================================
    // 13. MATH
    // ======================================================================
    static void exemploMath() {
        System.out.println(Math.max(3, 8));        // 8   maior
        System.out.println(Math.min(3, 8));        // 3   menor  (use para LIMITAR no máximo)
        System.out.println(Math.abs(-5));          // 5   valor absoluto
        System.out.println(Math.pow(2, 3));        // 8.0 potência (2 elevado a 3)
        System.out.println(Math.sqrt(16));         // 4.0 raiz quadrada
        System.out.println(Math.round(2.6));       // 3   arredonda
        // Limitar entre 0 e 100:  Math.max(0, Math.min(100, valor))
    }

    // ======================================================================
    // 15. TRY / CATCH
    // ======================================================================
    static void exemploTryCatch() {
        try {
            int n = Integer.parseInt("abc");       // dá erro (não é número)
            System.out.println(n);
        } catch (NumberFormatException e) {        // trata o erro sem derrubar o programa
            System.out.println("Não é um número!");
        }
    }

    // ======================================================================
    // 16. RECEITAS DE PROVA (padrões que se repetem)
    // ======================================================================

    // RECEITA A) COBRAR ANTES DO RESULTADO + validações (treino do F1)
    //   1. valide: já está no máximo? tem saldo?   -> return
    //   2. desconte o custo (saldo -= CUSTO)       -> mesmo se falhar, não devolve
    //   3. sorteie, chame o método que calcula, mostre o resultado
    static void receitaCobrarAntes() {
        int habilidade = 50;
        if (habilidade >= 100) {
            System.out.println("Já está no máximo!");
            return;
        }
        if (saldo < CUSTO_TREINO) {
            System.out.println("Saldo insuficiente!");
            return;
        }
        saldo -= CUSTO_TREINO;
        int sorteio = random.nextInt(10) + 1;
        int nova = treinar(habilidade, sorteio);
        System.out.println(nova > habilidade ? "Funcionou!" : "Falhou!");
        System.out.println("Saldo: R$ " + saldo);
    }

    // RECEITA B) DESCOBRIR A SORTE A PARTIR DO DESEMPENHO (para exibir)
    //   desempenho = habilidade + bonus + sorte   ->   sorte = desempenho - habilidade - bonus
    static int descobrirSorte(int desempenho, int habilidade, int bonus) {
        return desempenho - habilidade - bonus;
    }

    // RECEITA C) ACUMULAR e CONTAR
    //   pontos += pontosDaCorrida;   saldo += premio;   corridas++;

    // RECEITA D) VALIDAR ESCOLHA (estratégia/produto): fora do intervalo -> não executa
    static boolean escolhaValida(int escolha, int minimo, int maximo) {
        return escolha >= minimo && escolha <= maximo;
    }

    // RECEITA E) MENU PADRÃO (esqueleto de toda prova)
    //
    //   int opcao;
    //   do {
    //       opcao = exibirMenu();          // mostra e RETORNA a opção
    //       switch (opcao) {
    //           case 1: ...; break;
    //           case 0: System.out.println("Saindo"); break;
    //           default: System.out.println("Opção inválida!");
    //       }
    //   } while (opcao != 0);

    // RECEITA F) PERCENTUAL: valor * percentual / 100   (ex.: 20% de 150 -> 150 * 20 / 100)
    static int aplicarDesconto(int total, int percentual) {
        return total - (total * percentual / 100);
    }

    // ======================================================================
    // 17. ERROS COMUNS (cuidado na prova!)
    // ======================================================================
    //  - Usar == para comparar String            -> use .equals()
    //  - Esquecer o break no switch              -> executa os cases seguintes
    //  - Usar = no lugar de == dentro do if      -> "=" atribui, "==" compara
    //  - Divisão de inteiros: 10 / 4 dá 2        -> use 10 / 4.0 para 2.5
    //  - Esquecer ; no fim das instruções
    //  - Loop infinito (esqueceu de mudar a variável do while)
    //  - Índice fora do vetor: v[5] num vetor de 5 -> só existe de 0 a 4
    //  - Ordem das faixas no if: teste do MAIOR para o MENOR
    //  - nextInt() seguido de nextLine()         -> leia tudo com nextLine() + parseInt
    //  - Variável criada dentro do método não existe em outro método
    //    (para compartilhar: static fora dos métodos, ou passe por PARÂMETRO)
    //  - Esquecer "return" em método que devolve valor
    //  - Esquecer de limitar valores (habilidade passando de 100)

    // ======================================================================
    // MAIN: roda todos os exemplos (sem digitar nada)
    // ======================================================================
    public static void main(String[] args) {
        System.out.println("=== TIPOS ===");        exemploTipos();
        System.out.println("=== OPERADORES ===");   exemploOperadores();
        System.out.println("=== SAIDA ===");        exemploSaida();
        System.out.println("=== RANDOM ===");       exemploRandom();
        System.out.println("=== IF ===");           exemploIf(75);
        System.out.println("=== SWITCH ===");       exemploSwitch(2);
        System.out.println("=== LACOS ===");        exemploLacos();
        System.out.println("=== METODOS ===");      saudacao(nome);
        System.out.println(somar(2, 3) + " | " + treinar(98, 8) + " | " + calcularPontos(80));
        System.out.println("=== VETOR ===");        exemploVetor();
        for (int i = 1; i <= 7; i++) registrarHistorico(i * 10);   // testa vetor circular
        for (int i = 0; i < qtdHistorico; i++) System.out.print(historico[i] + " ");
        System.out.println();
        System.out.println("=== STRING ===");       exemploString();
        System.out.println("=== MATH ===");         exemploMath();
        System.out.println("=== TRY/CATCH ===");    exemploTryCatch();
        System.out.println("=== RECEITAS ===");
        receitaCobrarAntes();
        System.out.println(descobrirSorte(68, 50, 10) + " | " + escolhaValida(4, 1, 3)
                + " | " + aplicarDesconto(150, 10));
    }
}
