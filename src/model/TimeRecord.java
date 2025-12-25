package model;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class TimeRecord {

    private LocalDate date;
    private LocalTime checkIn;
    private LocalTime checkOut;
    private double hoursWorked;
    private double overtimeHours;

    // Validacao de Dominio (Domain Validation).
    // O construtor garante que o objeto nunca nasca em um estado invalido.
    // Isso centraliza a regra de negocio, tirando a responsabilidade da UI.
    public TimeRecord(LocalDate date, LocalTime checkIn, LocalTime checkOut, Employee employee) {
        this.date = date;
        this.checkIn = checkIn;
        this.checkOut = checkOut;

        // Regra 1: Consistencia temporal
        if (checkOut.isBefore(checkIn)) {
            throw new IllegalArgumentException("Logic Error: Check-out cannot be before check-in.");
        }

        long minutes = Duration.between(checkIn, checkOut).toMinutes();

        // Regra 2: Desconto automatico de 1h de almoco
        this.hoursWorked = Math.max(0, (minutes / 60.0) - 1);

        // Regra 3: Calculo base de hora extra (> 8h)
        this.overtimeHours = Math.max(0, this.hoursWorked - 8);

        // Regra 4: Validacao contra o cargo (Policy Check)
        Role currentRole = employee.getCurrentRole();
        int limit = (currentRole != null) ? currentRole.getOvertimeLimit() : 0;

        if (this.overtimeHours > limit) {
            throw new IllegalArgumentException("Policy Violation: Role " + currentRole.getTitle() +
                    " limited to " + limit + "h overtime.");
        }
    }

    public LocalDate getDate() { return date; }
    public LocalTime getCheckIn() { return checkIn; }
    public LocalTime getCheckOut() { return checkOut; }
    public double getHoursWorked() { return hoursWorked; }
    public double getOvertimeHours() { return overtimeHours; }
}