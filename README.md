# DevProjectA3
Avaliação UAM
Projeto de Gestão de Projetos

Sobre o Projeto

Este projeto é uma aplicação back-end simples para gerenciar projetos, tarefas e usuários. Desenvolvido com Java e Spring Boot, ele serve como um estudo de caso para aplicar os conceitos de Programação Orientada a Objetos (POO) em um ambiente de desenvolvimento moderno. A aplicação expõe uma API RESTful para manipulação dos dados, usando um banco de dados em memória para persistência.

Equipe e Informações do Curso

Matéria: Programação de Soluções Computacionais
Participantes:
    - Rebecca Scavazza Dionisio
    - Eduardo de Souza Leite
    - Lucas Nicolas Abreu Pereira
    - Marcos Vinicius Santos Soares

Requisitos e Tecnologias

O projeto foi estruturado para cumprir os seguintes requisitos:

POO: Uso de classes, objetos, encapsulamento, herança e polimorfismo.
Estruturas de Dados: Utilização de coleções do Java (ex: `ArrayList`).
Interação: Entrada e saída de dados via console (além da interação via API).
Tratamento de Erros: Demonstração de `try/catch`.
Ferramentas: Maven para gerenciamento de dependências.

As principais tecnologias utilizadas são:

Java 17
Spring Boot 3.1.4
Maven
Spring Data JPA
Banco de Dados H2 (em memória)
Lombok
Jakarta Persistence API

Estrutura do Projeto

O projeto segue a arquitetura em camadas, comum em aplicações Spring Boot:

`model/`: Contém as classes de entidade (`Projeto`, `Tarefa`, `Usuario`).
`repository/`: Interfaces que fornecem métodos para interagir com o banco de dados.
`service/`: Classes de lógica de negócio que orquestram as operações.
`controller/`: Endpoints da API REST que tratam as requisições HTTP.
`ConsoleExample.java`: Uma classe utilitária que demonstra os conceitos de POO via console, atendendo aos requisitos específicos do projeto.

Como Executar o Projeto

Para rodar a aplicação, é essencial utilizar um ambiente que tenha o Java (JDK 17) e o Maven instalados, como o GitHub Codespaces.

1.  Limpar o projeto:
    Limpe o cache e o diretório de compilação para garantir um novo build.
    bash mvn clean

2.  Executar a aplicação:
    Inicie a aplicação Spring Boot. O Maven fará o download das dependências e executará o servidor.
    bash mvn spring-boot:run

3.  Acesso à API:
    Após a inicialização, a API estará rodando na porta `8080`. Você pode usar um cliente HTTP (como Insomnia ou Postman) para interagir com os endpoints (ex: `GET http://localhost:8080/api/projetos`).

4.  Executar a Demonstração de POO:
    Para rodar a demonstração no console, você pode executar o `main` da classe `ConsoleExample.java` através do seu IDE ou usando o Maven.
    bash mvn exec:java -Dexec.mainClass="<pacote_da_classe>.ConsoleExample"
    (Substitua `<pacote_da_classe>` pelo nome do pacote onde você colocou a classe `ConsoleExample`)