package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    // Configuração JDBC.
    // O prefixo './data/' forca a criacao do arquivo de banco dentro da pasta do projeto.
    // Facilita o backup e a visualizacao do arquivo fisico.
    private static final String URL = "jdbc:h2:./data/hr_system";
    private static final String USER = "sa"; // User padrao do H2
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void setup() {
        // Pattern: Try-with-resources.
        // Garante que a conexao feche sozinha apos o bloco, prevenindo Connection Leaks.
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // DDL 1: Tabela Mestre (Funcionarios)
            String sqlEmployee = "CREATE TABLE IF NOT EXISTS employees (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(255), " +
                    "email VARCHAR(255), " +
                    "cpf VARCHAR(20), " +
                    "role_title VARCHAR(50), " +
                    "role_limit INT)";
            stmt.execute(sqlEmployee);

            // DDL 2: Tabela Detalhe (Registros de Ponto)
            // Criei uma Foreign Key (employee_id) para garantir integridade referencial.
            // O banco nao vai aceitar salvar ponto para um ID que nao existe na tabela employees.
            String sqlTime = "CREATE TABLE IF NOT EXISTS time_records (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "date DATE, " +
                    "check_in TIME, " +
                    "check_out TIME, " +
                    "employee_id INT, " +
                    "FOREIGN KEY (employee_id) REFERENCES employees(id))";
            stmt.execute(sqlTime);

            System.out.println(">> DB: Schema verified (Employees + TimeRecords tables).");

        } catch (SQLException e) {
            System.err.println("CRITICAL DB ERROR: " + e.getMessage());
        }
    }
}