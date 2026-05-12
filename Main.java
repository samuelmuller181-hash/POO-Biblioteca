package org.example;

public class Main {

    public static void main(String[] args) {

        Livro livro = new Livro("Principe", "Samuel");

        System.out.println("=== INFORMAÇÕES INICIAIS ===");
        livro.informacoes();

        System.out.println();

        System.out.println("=== VERIFICANDO DISPONIBILIDADE ===");
        livro.verificarDisponibilidade();

        System.out.println();

        System.out.println("=== REALIZANDO EMPRÉSTIMO ===");
        livro.emprestar("Carlos", "12/05/2026");

        System.out.println();

        System.out.println("=== STATUS APÓS EMPRÉSTIMO ===");
        livro.verificarDisponibilidade();

        System.out.println();

        System.out.println("=== INFORMAÇÕES DO LIVRO ===");
        livro.informacoes();

        System.out.println();

        System.out.println("=== DEVOLVENDO LIVRO ===");
        livro.devolver();

        System.out.println();

        System.out.println("=== Avaliando Livro===");
        livro.avaliandoLivro(9.0);

        System.out.println();

        System.out.println("=== STATUS FINAL ===");
        livro.verificarDisponibilidade();
    }
}