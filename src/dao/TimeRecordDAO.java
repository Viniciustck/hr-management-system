package dao;

import db.DatabaseConnection;
import model.Employee;
import model.TimeRecord;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TimeRecordDAO {

    public void save(TimeRecord record, int employeeId) {
        // SQL com chave estrangeira (employee_id).
        String sql = "INSERT INTO time_records (date, check_in, check_out, employee_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Conversao necessaria: Java Time API (LocalDate) -> SQL Date (Legacy).
            // O driver JDBC precisa dessa conversao explicita.
            stmt.setDate(1, Date.valueOf(record.getDate()));
            stmt.setTime(2, Time.valueOf(record.getCheckIn()));
            stmt.setTime(3, Time.valueOf(record.getCheckOut()));
            stmt.setInt(4, employeeId);

            stmt.execute();
            System.out.println(">> DAO: TimeRecord persisted.");

        } catch (SQLException e) {
            System.out.println(">> DB Error (Save Time): " + e.getMessage());
        }
    }

    // Busca apenas os registros de um funcionario especifico (WHERE employee_id = ?)
    public List<TimeRecord> findByEmployee(Employee emp) {
        List<TimeRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM time_records WHERE employee_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, emp.getId());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                // Conversao reversa: SQL Date -> Java Time API.
                java.time.LocalDate date = rs.getDate("date").toLocalDate();
                java.time.LocalTime in = rs.getTime("check_in").toLocalTime();
                java.time.LocalTime out = rs.getTime("check_out").toLocalTime();

                // Recrio o objeto. A validacao do construtor roda novamente aqui,
                // garantindo integridade dos dados que vieram do disco.
                TimeRecord record = new TimeRecord(date, in, out, emp);
                list.add(record);
            }

        } catch (SQLException e) {
            System.out.println(">> DB Error (Load Time): " + e.getMessage());
        }

        return list;
    }
}