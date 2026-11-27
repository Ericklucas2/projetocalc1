# Projeto Calculadora — FinançApp

**Autor:** Erick Lucas Oliveira

## Descrição
Projeto acadêmico em Java que realiza operações matemáticas básicas, com tratamento de erros, testes e documentação JavaDoc.

## Objetivo
Aplicar práticas de qualidade de software: implementação, testes, tratamento de erros, refatoração, documentação e versionamento.

## Tecnologias
- Java (JDK)
- Git e GitHub
- JavaDoc

## Operações
| Operação | Símbolo |
|---|---|
| Soma | `+` |
| Subtração | `-` |
| Multiplicação | `*` |
| Divisão inteira | `/` |

O método principal da classe `Calculadora` possui a assinatura `calc(int a, int b, String op)`. Divisão por zero gera `ArithmeticException`; operador inválido gera `IllegalArgumentException`. A divisão é inteira, conforme os tipos `int` solicitados.

## Estrutura
```text
projeto_calculadora/
├── src/calculadora/
│   ├── Calculadora.java
│   ├── Main_Calculadora.java
│   └── TesteCalculadora.java
├── docs/
│   └── index.html
└── README.md
```

## Compilar e executar
Na pasta do projeto:

```bash
javac -d out src/calculadora/*.java
```

Executar a calculadora:
```bash
java -cp out calculadora.Main_Calculadora
```

Executar os testes:
```bash
java -cp out calculadora.TesteCalculadora
```

Os testes exibem entradas, resultado esperado, resultado obtido e status. Foram verificados soma, subtração, multiplicação, divisão, divisão por zero e operador inválido.

## Prints
Adicione seus próprios prints da execução dos testes e da documentação JavaDoc na pasta `prints/` e insira-os aqui, por exemplo:

```markdown
![Testes executados](prints/testes.png)
![JavaDoc no navegador](prints/javadoc.png)
```

## JavaDoc
A documentação HTML foi gerada com:

```bash
javadoc -encoding UTF-8 -d docs -sourcepath src calculadora
```

Abra `docs/index.html` no navegador para visualizar a documentação.

## Refatoração e versionamento
A branch solicitada na atividade deve se chamar `Refatoracao`. Faça commits organizados e envie as branches `main` e `Refatoracao` para o GitHub.

## Repositório
**Link do GitHub:** substitua este texto pelo endereço do seu repositório depois de publicá-lo.
