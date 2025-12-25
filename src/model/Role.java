package model;

// Value Object: Representa o conceito de Cargo.
// Mantive simples e imutavel na pratica, servindo apenas para transportar regras (limite de horas).
public class Role {
    private String title;
    private int overtimeLimit;

    public Role(String title, int overtimeLimit) {
        this.title = title;
        this.overtimeLimit = overtimeLimit;
    }

    public String getTitle() { return title; }
    public int getOvertimeLimit() { return overtimeLimit; }
}