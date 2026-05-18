# Portifolio

Projeto Java simples criado com Maven. A aplicacao inicia um servidor web local, abre o navegador automaticamente e apresenta uma pagina estilizada do PortifolioHUB.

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
mvn exec:java
```

Tambem e possivel executar pela IDE, como IntelliJ IDEA, abrindo o projeto Maven e rodando a classe `Main`.

## Funcionalidade atual

Ao executar o projeto, a aplicacao:

- inicia um servidor HTTP local em uma porta livre;
- abre uma pagina web estilizada no navegador;
- apresenta o PortifolioHUB, tecnologias usadas e link para o repositorio.

## Observacoes

- O projeto ainda esta em fase inicial.
- A classe principal esta em `src/main/java/org/example/Main.java`.
- O nome do projeto no Maven esta definido como `Portifolio` em `pom.xml`.
