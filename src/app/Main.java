package app;

import db.DatabaseConnection;

public class Main {
    public static void main(String[] args) {
        System.out.println(">> Booting System...");

        // Strategia de Inicializacao:
        // Rodo o setup do banco antes de qualquer coisa.
        // Isso garante que as tabelas existam antes da UI tentar carregar dados.
        // Se falhar aqui, o app nem deve abrir.
        DatabaseConnection.setup();

        // Injecao de Dependencia manual: Inicio o sistema principal.
        new HRSystem().execute();
    }
}