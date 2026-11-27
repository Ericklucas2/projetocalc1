package calculadora;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Interface de terminal para utilizar a calculadora.
 *
 * @author Erick Lucas Oliveira
 * @version 1.2
 */
public class Main_Calculadora {

    /**
     * Cria a interface de terminal da calculadora.
     */
    public Main_Calculadora() {
    }


    /**
     * Inicia o menu da calculadora.
     *
     * @param args argumentos de execução
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();
        int escolha = 0;

        do {
            System.out.println("\n=== FinançApp - Calculadora ===");
            System.out.println("1 - Calcular");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");

            try {
                escolha = entrada.nextInt();

                if (escolha == 1) {
                    System.out.print("Primeiro número: ");
                    int a = entrada.nextInt();

                    System.out.print("Segundo número: ");
                    int b = entrada.nextInt();

                    System.out.print("Operador (+, -, *, /): ");
                    String op = entrada.next();

                    try {
                        int resultado = calculadora.calc(a, b, op);
                        System.out.println("Resultado: " + resultado);
                    } catch (ArithmeticException | IllegalArgumentException erro) {
                        System.out.println("Erro: " + erro.getMessage());
                    }

                } else if (escolha == 2) {
                    System.out.println("Programa encerrado.");
                } else {
                    System.out.println("Opção inválida. Escolha 1 ou 2.");
                }

            } catch (InputMismatchException erro) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                entrada.nextLine();
                escolha = 0;
            }

        } while (escolha != 2);

        entrada.close();
    }
}
