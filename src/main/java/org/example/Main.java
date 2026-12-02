package org.example;
import org.example.Model.*;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("projeto-jpa");

        Scanner scan = new Scanner(System.in);
        int opcao = 0;

        while(opcao != 9){
            System.out.println("--SISTEMA CURSOS--");
            System.out.println("1- Adicionar aluno");
            System.out.println("2- Adicionar curso");
            System.out.println("3- Adicionar matrícula");
            System.out.println("4- Listar alunos");
            System.out.println("5- Listar cursos");
            System.out.println("6- Listar matrículas");
            System.out.println("7- Buscar aluno por email");
            System.out.println("8- Buscar curso");
            System.out.println("9- Sair");

            opcao = scan.nextInt();
            scan.nextLine();

            if (opcao == 1){
                System.out.println("Insira o nome:");
                String nome = scan.nextLine();

                System.out.println("Insira o email:");
                String email = scan.nextLine();

                System.out.println("Insira a data de nascimento (AAAA-MM-DD):");
                LocalDate dataNascimento = LocalDate.parse(scan.nextLine());

                Aluno aluno = new Aluno(nome, email, dataNascimento);

                EntityManager em = emf.createEntityManager();
                em.getTransaction().begin();
                em.persist(aluno);
                em.getTransaction().commit();
                em.close();

                System.out.println("Cadastro feito!");

            }else if(opcao == 2){
                System.out.println("Insira o nome:");
                String nome = scan.nextLine();

                System.out.println("Insira a descricao:");
                String descricao = scan.nextLine();

                System.out.println("Insira a carga horária:");
                int cargaHoraria = scan.nextInt();

                Curso curso = new Curso(nome, descricao, cargaHoraria);

                EntityManager em = emf.createEntityManager();
                em.getTransaction().begin();
                em.persist(curso);
                em.getTransaction().commit();
                em.close();

                System.out.println("Cadastro feito!");

            }else if(opcao == 3){
                System.out.println("Insira a data da matrícula:");
                LocalDate dataMatricula = LocalDate.parse(scan.nextLine());

                System.out.println("Insira o email do aluno relacionado:");
                //achei melhor usar o email, pois duas pessoas podem ter o mesmo nome
                String email = scan.nextLine();

                EntityManager em = emf.createEntityManager();

                Aluno aluno = em.createQuery("SELECT a FROM Aluno a WHERE a.email = :email", Aluno.class)
                        .setParameter("email", email)
                        .getSingleResult();

                em.close();

                System.out.println("Insira o nome do curso relacionado:");
                String nome = scan.nextLine();

                EntityManager ema = emf.createEntityManager();

                Curso curso = ema.createQuery("SELECT c FROM Curso c WHERE c.nome = :nome", Curso.class)
                        .setParameter("nome", nome)
                        .getSingleResult();

                ema.close();

                Matricula matricula = new Matricula(dataMatricula, aluno, curso);

                EntityManager emb = emf.createEntityManager();
                emb.getTransaction().begin();
                emb.persist(matricula);
                emb.getTransaction().commit();
                emb.close();

                System.out.println("Cadastro feito!");

            }else if (opcao == 4) {
                EntityManager em = emf.createEntityManager();

                List<Aluno> alunos = em.createQuery("SELECT a FROM Aluno a", Aluno.class).getResultList();

                if(alunos.isEmpty()){
                    System.out.println("Nenhum aluno encontrado!");

                }else {
                    for (Aluno aluno : alunos) {
                        System.out.println("ID: " + aluno.getId());
                        System.out.println("Nome: " + aluno.getNome());
                        System.out.println("Email: " + aluno.getEmail());
                        System.out.println("Nascimento: " + aluno.getDataNascimento());
                        System.out.println("----------------------");
                    }
                }

                em.close();

            }else if(opcao == 5){
                EntityManager em = emf.createEntityManager();

                List<Curso> cursos = em.createQuery("SELECT c FROM Curso c", Curso.class).getResultList();

                if(cursos.isEmpty()){
                    System.out.println("Nenhum curso encontrado!");

                }else {
                    for (Curso curso : cursos) {
                        System.out.println("ID: " + curso.getId());
                        System.out.println("Nome: " + curso.getNome());
                        System.out.println("Descrição: " + curso.getDescricao());
                        System.out.println("Carga Horária: " + curso.getCargaHoraria());
                        System.out.println("----------------------");
                    }
                }

                em.close();

            }else if(opcao == 6){
                EntityManager em = emf.createEntityManager();

                List<Matricula> matriculas = em.createQuery("SELECT m FROM Matricula m", Matricula.class)
                        .getResultList();

                if (matriculas.isEmpty()) {
                    System.out.println("Nenhuma matrícula encontrada!");
                }else {
                    for (Matricula matricula : matriculas) {
                        System.out.println("ID: " + matricula.getId());
                        System.out.println("Data da matrícula: " + matricula.getDataMatricula());
                        System.out.println("Nome do aluno: " + matricula.getAluno().getNome());
                        System.out.println("Nome do curso: " + matricula.getCurso().getNome());
                        System.out.println("----------------------");
                    }
                }

                em.close();

            }else if (opcao == 7) {
                System.out.println("Insira o email do aluno que procura:");
                String email = scan.nextLine();

                EntityManager em = emf.createEntityManager();

                Aluno aluno = em.createQuery("SELECT a FROM Aluno a WHERE a.email = :email", Aluno.class)
                        .setParameter("email", email)
                        .getSingleResult();

                System.out.println("ID: " + aluno.getId());
                System.out.println("Nome: " + aluno.getNome());
                System.out.println("Email: " + aluno.getEmail());
                System.out.println("Nascimento: " + aluno.getDataNascimento());

                em.close();

            }else if(opcao == 8){
                System.out.println("Insira o nome do curso que procura:");
                String nome = scan.nextLine();

                EntityManager em = emf.createEntityManager();

                List<Curso> cursos = em.createQuery("SELECT c FROM Curso c WHERE c.nome LIKE :nome", Curso.class)
                        .setParameter("nome", "%" + nome + "%")
                        .getResultList();

                for (Curso curso : cursos) {
                    System.out.println("ID: " + curso.getId());
                    System.out.println("Nome: " + curso.getNome());
                    System.out.println("Descrição: " + curso.getDescricao());
                    System.out.println("Carga Horária: " + curso.getCargaHoraria());
                    System.out.println("----------------------");
                }

                em.close();

            }else if (opcao == 9){
                System.out.println("Saindo...");
                break;
            }
        }

        scan.close();
        emf.close();
    }
}
