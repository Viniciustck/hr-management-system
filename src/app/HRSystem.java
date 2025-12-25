package app;

import dao.EmployeeDAO;
import dao.TimeRecordDAO;
import model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class HRSystem {

    // Cache Strategy:
    // Mantenho HashMap para acesso O(1) (instantaneo) durante a operacao.
    // O banco so e acessado na inicializacao (Load) e na escrita (Save).
    private Map<Integer, Employee> employees = new HashMap<>();
    private Map<Integer, List<TimeRecord>> timeRecords = new HashMap<>();

    public void execute() {
        Scanner sc = new Scanner(System.in);

        // --- BOOTSTRAP PHASE ---
        System.out.println(">> System Boot: Loading data from disk...");

        // Passo 1: Carregar todos os funcionarios
        EmployeeDAO empDao = new EmployeeDAO();
        List<Employee> dbList = empDao.findAll();

        // Passo 2: Carregar o historico de ponto de cada um
        TimeRecordDAO timeDao = new TimeRecordDAO();

        for (Employee e : dbList) {
            // Hydration do cache de funcionarios
            employees.put(e.getId(), e);

            // Hydration do cache de pontos (Lazy Loading seria melhor em sistemas grandes, mas aqui fiz Eager)
            List<TimeRecord> history = timeDao.findByEmployee(e);
            if (!history.isEmpty()) {
                timeRecords.put(e.getId(), history);
            }
        }

        System.out.println(">> Boot Complete. " + employees.size() + " employees loaded in RAM.");
        // -----------------------

        int option = 0;

        do {
            System.out.println("\n===== HR SYSTEM PRO (V3.0) =====");
            System.out.println("1 - Hire Employee");
            System.out.println("2 - Register Time");
            System.out.println("3 - Show Records");
            System.out.println("0 - Exit");
            System.out.print("Option: ");

            try {
                option = Integer.parseInt(sc.nextLine());

                switch (option) {
                    case 1 -> hireEmployee(sc);
                    case 2 -> registerTime(sc);
                    case 3 -> showRecords(sc);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input format.");
            } catch (Exception e) {
                System.out.println("Unexpected Error: " + e.getMessage());
            }
        } while (option != 0);
    }

    private void hireEmployee(Scanner sc) {
        System.out.println("--- HIRING FORM ---");

        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (employees.containsKey(id)) {
            System.out.println("Error: ID collision detected.");
            return;
        }

        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        Employee emp = new Employee(id, name, email, cpf, LocalDate.now());

        System.out.println("Role: 1-Analyst | 2-Manager | 3-Intern");
        int roleOpt = Integer.parseInt(sc.nextLine());

        Role role = switch (roleOpt) {
            case 1 -> new Role("Analyst", 3);
            case 2 -> new Role("Manager", 0);
            default -> new Role("Intern", 0);
        };

        emp.promote(role);

        // Persistence: Salvar no DAO primeiro.
        EmployeeDAO dao = new EmployeeDAO();
        dao.save(emp);

        // Cache update: Salvar na RAM.
        employees.put(id, emp);

        System.out.println("Success: Employee saved to DB and Cache.");
    }

    private void registerTime(Scanner sc) {
        System.out.print("Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Employee emp = employees.get(id);

        if (emp == null) {
            System.out.println("Error: Employee not found in memory (Check DB consistency).");
            return;
        }

        System.out.print("In (HH:mm): ");
        LocalTime in = LocalTime.parse(sc.nextLine());
        System.out.print("Out (HH:mm): ");
        LocalTime out = LocalTime.parse(sc.nextLine());

        try {
            TimeRecord record = new TimeRecord(LocalDate.now(), in, out, emp);

            // 1. Atualizo Cache
            timeRecords.computeIfAbsent(id, k -> new ArrayList<>()).add(record);

            // 2. Persisto no DB (Relacionamento FK)
            TimeRecordDAO dao = new TimeRecordDAO();
            dao.save(record, id);

            System.out.println("Success: Time record logged and persisted. Overtime: " + record.getOvertimeHours());

        } catch (IllegalArgumentException e) {
            System.out.println("Business Rule Rejection: " + e.getMessage());
        }
    }

    private void showRecords(Scanner sc) {
        System.out.print("Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (!timeRecords.containsKey(id)) {
            System.out.println("No records found.");
            return;
        }

        Employee emp = employees.get(id);
        System.out.println("\n--- Report: " + emp.getName() + " [" + emp.getCurrentRole().getTitle() + "] ---");

        for (TimeRecord r : timeRecords.get(id)) {
            System.out.printf("Date: %s | In: %s | Out: %s | Extra: %.2f\n",
                    r.getDate(), r.getCheckIn(), r.getCheckOut(), r.getOvertimeHours());
        }
    }
}