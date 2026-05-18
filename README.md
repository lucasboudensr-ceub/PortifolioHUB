# Portifolio

Projeto Java simples criado com Maven. No estado atual, a aplicacao executa uma classe principal e imprime uma mensagem de boas-vindas no console.

## Tecnologias

- Java 25
- Maven

## Estrutura do projeto

```text
.
+-- pom.xml
`-- src
    `-- main
        `-- java
            `-- org
                `-- example
                    `-- Main.java
```

## Requisitos

- JDK 25 ou superior instalado
- Maven instalado e configurado no PATH

Para verificar as instalacoes:

```bash
java --version
mvn --version
```

## Como executar

Compile o projeto:

```bash
mvn clean compile
```

Execute a classe principal:

```bash
mvn exec:java -Dexec.mainClass="org.example.Main"
```

Caso o plugin `exec-maven-plugin` nao esteja configurado, tambem e possivel executar pela IDE, como IntelliJ IDEA, abrindo o projeto Maven e rodando a classe `Main`.

## Funcionalidade atual

Ao executar o projeto, a aplicacao imprime:

```text
Bem Vindo ao Portfolio!
```

## Observacoes

- O projeto ainda esta em fase inicial.
- A classe principal esta em `src/main/java/org/example/Main.java`.
- O nome do projeto no Maven esta definido como `Portifolio` em `pom.xml`.
