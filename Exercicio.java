import java.util.Scanner;

public class Exercicio {

    public static Scanner input = new Scanner(System.in);
    public static final int TAMANHO_VETOR = 30;

    public static int[] conjuntoA = new int[TAMANHO_VETOR];
    public static int[] conjuntoB = new int[TAMANHO_VETOR];
    public static int tamanhoA = 0;
    public static int tamanhoB = 0;

    public static void main(String[] args) {
        int opcao;
        do {
            mostrarMenu();
            opcao = input.nextInt();

            switch (opcao) {
                case 1 -> opcao1(); // Inserir no A
                case 2 -> opcao2(); // Inserir no B
                case 3 -> imprimirConjuntos();
                case 4 -> imprimirUniao();
                case 5 -> imprimirIntersecao();
                case 6 -> imprimirDiferencaAB();
                case 7 -> imprimirDiferencaBA();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    public static void mostrarMenu() {
        System.out.println("\nMENU:");
        System.out.println("1) Inserir um elemento no conjunto A");
        System.out.println("2) Inserir um elemento no conjunto B");
        System.out.println("3) Imprimir os conjuntos A e B");
        System.out.println("4) União de A e B");
        System.out.println("5) Interseção de A e B");
        System.out.println("6) Diferença A - B");
        System.out.println("7) Diferença B - A");
        System.out.println("0) Sair");
        System.out.print("Escolha uma opção: ");
    }

    // Busca sequencial simples
    public static int buscaSequencial(int[] vetor, int tam, int x) {
        for (int i = 0; i < tam; i++) {
            if (vetor[i] == x) return i;
        }
        return -1;
    }

    // Inserir no conjunto A
    public static void opcao1() {
        while (tamanhoA < TAMANHO_VETOR) {
            System.out.print("Digite um elemento para o conjunto A (0 para voltar): ");
            int valor = input.nextInt();
            if (valor == 0) break;
            if (buscaSequencial(conjuntoA, tamanhoA, valor) == -1) {
                conjuntoA[tamanhoA++] = valor;
                System.out.println("Elemento adicionado!");
            } else {
                System.out.println("Elemento já existe!");
            }
        }
    }

    // Inserir no conjunto B
    public static void opcao2() {
        while (tamanhoB < TAMANHO_VETOR) {
            System.out.print("Digite um elemento para o conjunto B (0 para voltar): ");
            int valor = input.nextInt();
            if (valor == 0) break;
            if (buscaSequencial(conjuntoB, tamanhoB, valor) == -1) {
                conjuntoB[tamanhoB++] = valor;
                System.out.println("Elemento adicionado!");
            } else {
                System.out.println("Elemento já existe!");
            }
        }
    }

    // Imprimir A e B
    public static void imprimirConjuntos() {
        System.out.print("Conjunto A: ");
        for (int i = 0; i < tamanhoA; i++) System.out.print(conjuntoA[i] + " ");
        System.out.println();

        System.out.print("Conjunto B: ");
        for (int i = 0; i < tamanhoB; i++) System.out.print(conjuntoB[i] + " ");
        System.out.println();
    }

    // União A ∪ B
    public static void imprimirUniao() {
        System.out.print("União A ∪ B: ");
        int[] uniao = new int[TAMANHO_VETOR * 2];
        int tamUniao = 0;

        // Adiciona todos de A
        for (int i = 0; i < tamanhoA; i++) uniao[tamUniao++] = conjuntoA[i];

        // Adiciona de B se não existir em A
        for (int i = 0; i < tamanhoB; i++) {
            if (buscaSequencial(uniao, tamUniao, conjuntoB[i]) == -1) {
                uniao[tamUniao++] = conjuntoB[i];
            }
        }

        for (int i = 0; i < tamUniao; i++) System.out.print(uniao[i] + " ");
        System.out.println();
    }

    // Interseção A ∩ B
    public static void imprimirIntersecao() {
        System.out.print("Interseção A ∩ B: ");
        for (int i = 0; i < tamanhoA; i++) {
            if (buscaSequencial(conjuntoB, tamanhoB, conjuntoA[i]) != -1) {
                System.out.print(conjuntoA[i] + " ");
            }
        }
        System.out.println();
    }

    // Diferença A - B
    public static void imprimirDiferencaAB() {
        System.out.print("Diferença A - B: ");
        for (int i = 0; i < tamanhoA; i++) {
            if (buscaSequencial(conjuntoB, tamanhoB, conjuntoA[i]) == -1) {
                System.out.print(conjuntoA[i] + " ");
            }
        }
        System.out.println();
    }

    // Diferença B - A
    public static void imprimirDiferencaBA() {
        System.out.print("Diferença B - A: ");
        for (int i = 0; i < tamanhoB; i++) {
            if (buscaSequencial(conjuntoA, tamanhoA, conjuntoB[i]) == -1) {
                System.out.print(conjuntoB[i] + " ");
            }
        }
        System.out.println();
    }
}