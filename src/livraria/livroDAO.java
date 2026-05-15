package livraria;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class livroDAO {

    public void inserirLivro(String titulo, String autor, double preco) {

        String sql = "INSERT INTO livros (titulo, autor, preco) VALUES (?, ?, ?)";

        try {

            Connection conn = Conexao.conectar();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, titulo);
            stmt.setString(2, autor);
            stmt.setDouble(3, preco);

            stmt.executeUpdate();

            System.out.println("Livro inserido com sucesso!");

            stmt.close();
            conn.close();

        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());
        }
    }
}