package model;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class RegistroPonto {

    private LocalDate data;
    private LocalTime horaEntrada;
    private LocalTime horaSaida;
    private double horasTrabalhadas;
    private double horasExtras;

    public RegistroPonto(LocalDate data, LocalTime horaEntrada, LocalTime horaSaida, Funcionario funcionario) {

        this.data = data;
        this.horaEntrada = horaEntrada;
        this.horaSaida = horaSaida;

        LocalTime entradaMinima = LocalTime.of(6, 0);
        LocalTime saidaMaxima = LocalTime.of(22, 0);

        if (!funcionario.podeRegistrarPonto()) {
            throw new IllegalArgumentException("Este funcionário não registra ponto.");
        }

        if (horaEntrada.isBefore(entradaMinima)) {
            throw new IllegalArgumentException("Entrada antes das 06:00 não permitida.");
        }

        if (horaSaida.isAfter(saidaMaxima)) {
            throw new IllegalArgumentException("Saída após 22:00 não permitida.");
        }

        if (!horaSaida.isAfter(horaEntrada)) {
            throw new IllegalArgumentException("Saída deve ser após a entrada.");
        }

        long minutos = Duration.between(horaEntrada, horaSaida).toMinutes();
        double horasBrutas = minutos / 60.0;

        this.horasTrabalhadas = horasBrutas - 1;
        if (this.horasTrabalhadas < 0) this.horasTrabalhadas = 0;

        this.horasExtras = this.horasTrabalhadas - 8;
        if (this.horasExtras < 0) this.horasExtras = 0;

        if (this.horasExtras > funcionario.getLimiteHorasExtras()) {
            throw new IllegalArgumentException("Limite de horas extras excedido.");
        }
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHoraEntrada() {
        return horaEntrada;
    }

    public LocalTime getHoraSaida() {
        return horaSaida;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public double getHorasExtras() {
        return horasExtras;
    }
}
