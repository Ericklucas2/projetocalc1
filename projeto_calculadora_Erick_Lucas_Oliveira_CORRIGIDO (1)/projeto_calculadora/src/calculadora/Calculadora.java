package calculadora;

/**
 * Executa operações matemáticas básicas para o FinançApp.
 *
 * @author Erick Lucas Oliveira
 * @version 1.2
 */
public class Calculadora {

    /**
     * Cria uma calculadora.
     */
    public Calculadora() {
    }


    /**
     * Calcula uma operação entre dois números inteiros.
     *
     * @param a primeiro número
     * @param b segundo número
     * @param op operador: +, -, * ou /
     * @return resultado inteiro da operação
     * @throws ArithmeticException se houver divisão por zero
     * @throws IllegalArgumentException se o operador for inválido ou nulo
     */
    public int calc(int a, int b, String op) {
        if (op == null) {
            throw new IllegalArgumentException("O operador não pode ser nulo.");
        }

        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    throw new ArithmeticException("Não é possível dividir por zero.");
                }
                return a / b;
            default:
                throw new IllegalArgumentException("Operação inválida: " + op);
        }
    }
}
