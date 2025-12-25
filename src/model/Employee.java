package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Employee {

    private int id;
    private String name;
    private String email;
    private String cpf;
    private LocalDate hireDate;

    // Design Decision: Composicao sobre Heranca.
    // Em vez de criar classes filhas (Analyst extends Employee), uso uma lista de Roles.
    // Isso permite evolucao dinamica do funcionario sem recriar o objeto na memoria.
    private List<Role> roles;
    private EmployeeStatus status;

    public Employee(int id, String name, String email, String cpf, LocalDate hireDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.cpf = cpf;
        this.hireDate = hireDate;

        // Inicializacao defensiva para evitar NullPointerException.
        this.status = EmployeeStatus.ACTIVE;
        this.roles = new ArrayList<>();
    }

    public void promote(Role newRole) {
        this.roles.add(newRole);
    }

    public Role getCurrentRole() {
        if (roles.isEmpty()) return null;
        // Logica LIFO (Last In, First Out) para pegar o cargo atual.
        return roles.get(roles.size() - 1);
    }

    // Getters necessarios para o DAO fazer o binding no SQL.
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCpf() { return cpf; }
}