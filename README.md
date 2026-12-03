# Sistema de Gerenciamento de Cursos

Projeto desenvolvido no Módulo 5 de comunicação de Java com SQL do 3035Teach para o gerenciamento de alunos,
cursos e matrículas de uma escola de cursos livres, utilizando JPA e PostgreSQL para persistência dos dados.

## Tecnologias utilizadas

- Java
- JPA
- Hibernate
- PostgreSQL
- Maven

## Funcionalidades

O sistema possui um menu interativo no console que permite:

- Cadastrar alunos;
- Cadastrar cursos;
- Realizar matrículas de alunos em cursos;
- Listar todos os alunos cadastrados;
- Listar todos os cursos disponíveis;
- Listar todas as matrículas, exibindo o aluno e o curso relacionados;
- Buscar alunos pelo e-mail;
- Buscar cursos pelo nome ou parte dele.

## Estrutura do projeto

O projeto possui as seguintes classes principais:

- `Main.java`: responsável pelo menu e pelas operações do sistema.
- `Aluno.java`: representa os alunos cadastrados.
- `Curso.java`: representa os cursos disponíveis.
- `Matricula.java`: representa as matrículas, relacionando alunos e cursos.

O arquivo `persistence.xml` contém as configurações de conexão com o PostgreSQL e as configurações de persistência do JPA.

## Banco de dados

O sistema utiliza PostgreSQL para armazenar os dados.

As tabelas são gerenciadas pelo Hibernate a partir das entidades Java, utilizando as anotações de mapeamento do JPA.

O relacionamento entre as entidades é realizado por meio de `ManyToOne` e `OneToMany`, permitindo que um aluno tenha várias 
matrículas e que um curso possua vários alunos matriculados.

## Como executar

1. Tenha o Java e o PostgreSQL instalados.
2. Crie um banco de dados chamado `sistema-cursos`.
3. Abra o arquivo `persistence.xml` e configure o usuário e a senha do PostgreSQL.
4. Abra o projeto em uma IDE compatível com Maven.
5. Aguarde o carregamento das dependências.
6. Execute a classe `Main.java`.

Após iniciar a aplicação, o menu será exibido no console, permitindo acessar as funcionalidades do sistema.
