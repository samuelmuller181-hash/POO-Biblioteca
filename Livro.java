package org.example;

public class Livro {

    private String titulo;
    private String autor;
    private boolean disponivel;
    private String pessoaComLivro;
    private String dataEmprestimo;
    private double avaliarLivro;

    public Livro(String titulo, String autor) {

        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
        this.pessoaComLivro = "";
        this.dataEmprestimo = "";
        this.avaliarLivro = 0;
    }

    public void verificarDisponibilidade() {

        if (disponivel) {

            System.out.println(titulo + " está disponível");

        } else {

            System.out.println(
                    titulo + " não está disponível no momento. "
                            + pessoaComLivro
                            + " pegou o livro no dia: "
                            + dataEmprestimo
            );
        }
    }

    public void emprestar(String nomePessoa, String data) {

        if (disponivel) {

            pessoaComLivro = nomePessoa;

            dataEmprestimo = data;

            disponivel = false;

            System.out.println(
                    "Parabéns, "
                            + nomePessoa
                            + " pegou emprestado o livro: "
                            + titulo
            );

        } else {

            System.out.println(
                    "Livro já emprestado para: "
                            + pessoaComLivro
            );
        }
    }

    public void devolver() {

        if (!disponivel) {

            System.out.println(
                    "Devolução concluída: "
                            + titulo
            );

            disponivel = true;

            pessoaComLivro = "";

            dataEmprestimo = "";

        } else {

            System.out.println(
                    "Livro "
                            + titulo
                            + " já está na biblioteca"
            );
        }
    }

    public void avaliandoLivro(double nota) {

        if (nota >= 0 && nota <= 10) {

            avaliarLivro = nota;

            System.out.println(
                    "O livro recebeu nota: "
                            + avaliarLivro
            );

        } else {

            System.out.println(
                    "A nota precisa ser entre 0 e 10"
            );
        }
    }

    public void informacoes() {

        System.out.println("Título: " + titulo);

        System.out.println("Autor: " + autor);

        System.out.println("Disponível: " + disponivel);

        System.out.println("Avaliação: " + avaliarLivro);

        if (!pessoaComLivro.isEmpty()) {

            System.out.println(
                    "Com o livro: "
                            + pessoaComLivro
            );
        }

        if (!dataEmprestimo.isEmpty()) {

            System.out.println(
                    "Data do empréstimo: "
                            + dataEmprestimo
            );
        }
    }
}