package model;

// Enum: Segurança. Evita que alguém escreva "Deemitido" errado no banco.
public enum EmployeeStatus {
    ACTIVE,
    TERMINATED,
    VACATION
}