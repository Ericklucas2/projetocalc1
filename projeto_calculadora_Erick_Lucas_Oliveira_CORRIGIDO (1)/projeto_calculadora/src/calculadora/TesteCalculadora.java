package calculadora;

/**
 * Testes automatizados básicos para a classe Calculadora.
 *
 * @author Erick Lucas Oliveira
 * @version 1.2
 */
public class TesteCalculadora {

    /**
     * Cria a estrutura de testes e uma calculadora para os cenários.
     */
    public TesteCalculadora() {
    }


    private final Calculadora calculadora = new Calculadora();
    private int aprovados = 0;
    private int reprovados = 0;

    /**
     * Confere se o valor retornado é igual ao esperado.
     *
     * @param nome nome do teste
     * @param esperado resultado esperado
     * @param obtido resultado obtido
     */
    private void conferirResultado(String nome, int esperado, int obtido) {
        boolean passou = esperado == obtido;
        mostrarResultado(nome, String.valueOf(esperado), String.valueOf(obtido), passou);
    }

    /**
     * Confere se uma operação produz a exceção esperada.
     *
     * @param nome nome do teste
     * @param a primeiro valor
     * @param b segundo valor
     * @param op operador
     * @param tipoErro classe da exceção esperada
     */
    private void conferirErro(String nome, int a, int b, String op,
                              Class<? extends Exception> tipoErro) {
        try {
            int obtido = calculadora.calc(a, b, op);
            mostrarResultado(nome, tipoErro.getSimpleName(),
                    "Nenhuma exceção (resultado " + obtido + ")", false);
        } catch (Exception erro) {
            boolean passou = tipoErro.isInstance(erro);
            mostrarResultado(nome, tipoErro.getSimpleName(),
                    erro.getClass().getSimpleName(), passou);
        }
    }

    /**
     * Exibe o esperado, o obtido e o status do cenário.
     *
     * @param nome nome do teste
     * @param esperado resultado esperado
     * @param obtido resultado obtido
     * @param passou indica se o teste passou
     */
    private void mostrarResultado(String nome, String esperado,
                                  String obtido, boolean passou) {
        System.out.println("\nTeste: " + nome);
        System.out.println("Esperado: " + esperado);
        System.out.println("Obtido: " + obtido);
        System.out.println("Status: " + (passou ? "APROVADO" : "REPROVADO"));

        if (passou) {
            aprovados++;
        } else {
            reprovados++;
        }
    }

    /**
     * Executa todos os cenários e mostra o resumo.
     *
     * @param args argumentos de execução
     */
    public static void main(String[] args) {
        TesteCalculadora teste = new TesteCalculadora();

        teste.conferirResultado("Soma", 17, teste.calculadora.calc(9, 8, "+"));
        teste.conferirResultado("Subtração", 1, teste.calculadora.calc(9, 8, "-"));
        teste.conferirResultado("Multiplicação", 72, teste.calculadora.calc(9, 8, "*"));
        teste.conferirResultado("Divisão", 2, teste.calculadora.calc(16, 8, "/"));

        teste.conferirErro("Divisão por zero", 9, 0, "/",
                ArithmeticException.class);
        teste.conferirErro("Operador inválido", 9, 8, "%",
                IllegalArgumentException.class);

        System.out.println("\n=== Resumo dos testes ===");
        System.out.println("Aprovados: " + teste.aprovados);
        System.out.println("Reprovados: " + teste.reprovados);
    }
}
