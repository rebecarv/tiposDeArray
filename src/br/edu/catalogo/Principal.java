package br.edu.catalogo;

public class Principal {
    public static void main(String[] args) {
        // Dados dos livros definidos diretamente no código
        String[] titulos = {
            "Use a Cabeça! Java",
            "Código Limpo",
            "Java Efetivo",
            "O Programador Pragmático",
            "Core Java"
        };
        String[] autores = {
            "Kathy Sierra e Bert Bates",
            "Robert C. Martin",
            "Joshua Bloch",
            "Andrew Hunt e David Thomas",
            "Cay S. Horstmann"
        };
        int[] anos = { 2003, 2008, 2001, 1999, 1996 };

        // Array de 5 objetos Livro
        Livro[] livros = new Livro[5];

        // Laço para preencher o array usando o construtor
        for (int i = 0; i < livros.length; i++) {
            livros[i] = new Livro(titulos[i], autores[i], anos[i]);
        }

        String palavraChave = "Java";
        System.out.println("Livros com \"" + palavraChave + "\" no título:");
        System.out.println("--------------------------------------------------");

        // Laço para exibir apenas os livros cujo título contém a palavra-chave
        for (int i = 0; i < livros.length; i++) {
            if (livros[i].getTitulo().contains(palavraChave)) {
                livros[i].exibirInformacoes();
            }
        }
    }
}