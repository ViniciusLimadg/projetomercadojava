package database;
import java.sql.Connection;
import java.sql.DriverManager;

public class conexaoMysql {
    private static final String URL = "jdbc:sqlite:C:/Users/pc/projetoDouglas/mercadodatabase";

    public static Connection conectar() {
        try {
            Class.forName("org.sqlite.JDBC");
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao conectar ao SQLite: " + e.getMessage());
        }
    }
}
