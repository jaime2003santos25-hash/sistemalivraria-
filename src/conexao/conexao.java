package conexao;

import java.sql.Connection;
import java.sql.DriverManager;

public class conexao {

    public static Connection conectar() {

        try {

            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/livraria",
                "root",
                "senha"
            );

        } catch (Exception e) {

            System.out.println("Erro na conexão: " + e.getMessage());
            return null;
        }
    }
}