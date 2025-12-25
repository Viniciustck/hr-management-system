package dao;

import db.DatabaseConnection;
import model.Employee;
import model.Role;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public void save(Employee emp) {
        // Uso de PreparedStatement obrigatorio para evitar SQL Injection.
        String sql = "INSERT INTO employees (id, name, email, cpf, role_title, role_limit) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, emp.getId());
            stmt.setString(2, emp.getName());
            stmt.setString(3, emp.getEmail());
            stmt.setString(4, emp.getCpf());

            // Tratamento de Null Object pattern simplificado.
            // Se nao tiver cargo, salvo strings padrao para nao quebrar a integridade do banco.
            Role currentRole = emp.getCurrentRole();
            if (currentRole != null) {
                stmt.setString(5, currentRole.getTitle());
                stmt.setInt(6, currentRole.getOvertimeLimit());
            } else {
                stmt.setString(5, "None");
                stmt.setInt(6, 0);
            }

            stmt.execute();
            System.out.println(">> DAO: Employee persisted.");

        } catch (SQLException e) {
            System.out.println(">> DB Error (Save Employee): " + e.getMessage());
        }
    }

    public List<Employee> findAll() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // ORM Manual (Object-Relational Mapping).
                // Converto o ResultSet (Tabela) de volta para Objetos Java.
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String cpf = rs.getString("cpf");

                // TODO: Futuramente implementar coluna de data de contratacao no DB.
                Employee emp = new Employee(id, name, email, cpf, java.time.LocalDate.now());

                String roleTitle = rs.getString("role_title");
                int roleLimit = rs.getInt("role_limit");

                if (roleTitle != null && !roleTitle.equals("None")) {
                    emp.promote(new Role(roleTitle, roleLimit));
                }

                list.add(emp);
            }

        } catch (SQLException e) {
            System.out.println(">> DB Error (Load Employees): " + e.getMessage());
        }

        return list;
    }
}