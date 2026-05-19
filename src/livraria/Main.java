package livraria;

import livro.Livro;

public class Main {

    public static void main(String[] args) {

        LivroDAO dao = new LivroDAO();

        // Inserindo livros
        dao.inserirLivro(
            new Livro(
                "Java Básico",
                "Denilson Silva",
                59.90
            )
        );

        dao.inserirLivro(
            new Livro(
                "POO na Prática",
                "Fernando Lima",
                79.90
            )
        );

        dao.inserirLivro(
            new Livro(
                "Banco de Dados MySQL",
                "Carla Mendes",
                89.50
            )
        );

        dao.inserirLivro(
            new Livro(
                "Redes de Computadores",
                "Ricardo Souza",
                120.00
            )
        );

        dao.inserirLivro(
            new Livro(
                "Segurança da Informação",
                "Amanda Rocha",
                149.90
            )
        );

        // Listando livros
        ListarLivros lista = new ListarLivros();
        lista.listar();
    }
}